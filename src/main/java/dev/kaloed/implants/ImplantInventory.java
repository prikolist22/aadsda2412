package dev.kaloed.implants;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;

/**
 * One-slot inventory backing the implant slot.
 * Server side: reads/writes the player attachment. Client side: a mirror that the
 * screen handler sync packets fill in (same pattern as any other slot).
 */
public final class ImplantInventory implements Inventory {
    private final PlayerEntity owner;
    private final boolean authoritative;
    private ItemStack clientMirror = ItemStack.EMPTY;

    public ImplantInventory(PlayerEntity owner, boolean authoritative) {
        this.owner = owner;
        this.authoritative = authoritative;
    }

    private ItemStack read() {
        return authoritative ? ImplantAttachments.get(owner) : clientMirror;
    }

    private void write(ItemStack stack) {
        if (authoritative) {
            ImplantAttachments.set(owner, stack);
        } else {
            clientMirror = stack;
        }
    }

    @Override
    public int size() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return read().isEmpty();
    }

    @Override
    public ItemStack getStack(int slot) {
        return slot == 0 ? read() : ItemStack.EMPTY;
    }

    @Override
    public ItemStack removeStack(int slot, int amount) {
        if (slot != 0 || amount <= 0) {
            return ItemStack.EMPTY;
        }
        ItemStack current = read();
        if (current.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack copy = current.copy();
        ItemStack taken = copy.split(amount);
        write(copy);
        return taken;
    }

    @Override
    public ItemStack removeStack(int slot) {
        if (slot != 0) {
            return ItemStack.EMPTY;
        }
        ItemStack current = read();
        write(ItemStack.EMPTY);
        return current;
    }

    @Override
    public void setStack(int slot, ItemStack stack) {
        if (slot == 0) {
            write(stack);
        }
    }

    @Override
    public void markDirty() {
        // The stack may have been changed in place by the click logic; re-set a copy so it is persisted and synced.
        if (authoritative) {
            ItemStack current = read();
            if (!current.isEmpty()) {
                write(current.copy());
            }
        }
    }

    @Override
    public boolean canPlayerUse(PlayerEntity player) {
        return true;
    }

    @Override
    public void clear() {
        write(ItemStack.EMPTY);
    }
}
