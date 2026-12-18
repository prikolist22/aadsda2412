package dev.kaloed.implants;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

/**
 * Per-player storage of the implant slot content. Saved with the player, kept on death,
 * synced to the owning client (so renderers can read it later via {@link #get}).
 */
public final class ImplantAttachments {
    public static final AttachmentType<ItemStack> IMPLANT = AttachmentRegistry.create(
            Implants.id("implant"),
            builder -> builder
                    .persistent(ItemStack.OPTIONAL_CODEC)
                    .copyOnDeath()
                    .syncWith(ItemStack.OPTIONAL_PACKET_CODEC, AttachmentSyncPredicate.targetOnly()));

    private ImplantAttachments() {}

    public static void init() {
        // forces class loading so the attachment is registered during mod init
    }

    /** Never mutate the returned stack; use {@link #set}. */
    public static ItemStack get(PlayerEntity player) {
        return player.getAttachedOrElse(IMPLANT, ItemStack.EMPTY);
    }

    public static void set(PlayerEntity player, ItemStack stack) {
        if (stack.isEmpty()) {
            player.removeAttached(IMPLANT);
        } else {
            player.setAttached(IMPLANT, stack);
        }
    }
}
