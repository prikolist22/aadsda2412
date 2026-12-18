package dev.kaloed.implants.mixin;

import dev.kaloed.implants.ImplantInventory;
import dev.kaloed.implants.ImplantItem;
import dev.kaloed.implants.ImplantSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerScreenHandler.class)
public abstract class PlayerScreenHandlerMixin extends ScreenHandler {
    protected PlayerScreenHandlerMixin(ScreenHandlerType<?> type, int syncId) {
        super(type, syncId);
    }

    // Appended last on purpose: vanilla slot indices (0..45) stay unchanged.
    @Inject(method = "<init>", at = @At("TAIL"))
    private void implants$addImplantSlot(PlayerInventory inventory, boolean onServer, PlayerEntity owner, CallbackInfo ci) {
        boolean authoritative = owner instanceof ServerPlayerEntity;
        this.addSlot(new ImplantSlot(new ImplantInventory(owner, authoritative), 0, ImplantSlot.GUI_X, ImplantSlot.GUI_Y));
    }

    @Inject(method = "quickMove", at = @At("HEAD"), cancellable = true)
    private void implants$quickMove(PlayerEntity player, int slotIndex, CallbackInfoReturnable<ItemStack> cir) {
        if (slotIndex < 0 || slotIndex >= this.slots.size()) {
            return;
        }
        Slot slot = this.slots.get(slotIndex);
        if (!slot.hasStack()) {
            return;
        }
        ItemStack stack = slot.getStack();

        if (slot instanceof ImplantSlot) {
            // Implant slot -> main inventory + hotbar (vanilla indices 9..44, end exclusive 45).
            ItemStack original = stack.copy();
            if (!this.insertItem(stack, 9, 45, false)) {
                cir.setReturnValue(ItemStack.EMPTY);
                return;
            }
            slot.setStack(stack.isEmpty() ? ItemStack.EMPTY : stack);
            slot.markDirty();
            cir.setReturnValue(original);
            return;
        }

        if (stack.getItem() instanceof ImplantItem) {
            Slot target = implants$findImplantSlot();
            if (target != null && !target.hasStack()) {
                ItemStack original = stack.copy();
                target.setStack(stack.split(1));
                target.markDirty();
                slot.setStack(stack.isEmpty() ? ItemStack.EMPTY : stack);
                slot.markDirty();
                cir.setReturnValue(original);
            }
            // implant slot occupied: fall through to vanilla behaviour
        }
    }

    private Slot implants$findImplantSlot() {
        for (Slot s : this.slots) {
            if (s instanceof ImplantSlot) {
                return s;
            }
        }
        return null;
    }
}
