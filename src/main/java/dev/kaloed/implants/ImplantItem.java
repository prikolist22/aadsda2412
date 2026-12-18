package dev.kaloed.implants;

import net.minecraft.item.Item;

/** Base class for everything that can go into the implant slot. Behaviour hooks come later. */
public class ImplantItem extends Item {
    public ImplantItem(Settings settings) {
        super(settings);
    }
}
