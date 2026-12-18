package dev.kaloed.implants;

import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

public final class ImplantSlot extends Slot {
    /**
     * Position inside the player inventory GUI (GUI-relative pixels).
     * (77, 44) is directly above the vanilla offhand slot (77, 62). Change here only; the frame follows.
     */
    public static final int GUI_X = 77;
    public static final int GUI_Y = 44;

    public ImplantSlot(Inventory inventory, int index, int x, int y) {
        super(inventory, index, x, y);
    }

    @Override
    public boolean canInsert(ItemStack stack) {
        return stack.getItem() instanceof ImplantItem;
    }

    @Override
    public int getMaxItemCount() {
        return 1;
    }
}
