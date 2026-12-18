package dev.kaloed.implants.mixin.client;

import dev.kaloed.implants.ImplantSlot;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {
    // Slot frame colours (ARGB). Interior is slightly teal so the slot reads as "special".
    private static final int FRAME_LIGHT = 0xFFFFFFFF;
    private static final int FRAME_DARK = 0xFF373737;
    private static final int FRAME_INNER = 0xFF86A3AD;

    // The vanilla texture has no frame at the implant slot position, so draw one right after the background.
    @Inject(method = "drawBackground", at = @At("TAIL"))
    private void implants$drawImplantSlotFrame(DrawContext context, float delta, int mouseX, int mouseY, CallbackInfo ci) {
        HandledScreenAccessor screen = (HandledScreenAccessor) (Object) this;
        int x = screen.implants$getX() + ImplantSlot.GUI_X;
        int y = screen.implants$getY() + ImplantSlot.GUI_Y;
        context.fill(x - 1, y - 1, x + 17, y + 17, FRAME_LIGHT);
        context.fill(x - 1, y - 1, x + 16, y + 16, FRAME_DARK);
        context.fill(x, y, x + 16, y + 16, FRAME_INNER);
    }
}
