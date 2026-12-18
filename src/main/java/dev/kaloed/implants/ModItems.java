package dev.kaloed.implants;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;

public final class ModItems {
    public static final Item TEST_IMPLANT = register("test_implant");

    public static final RegistryKey<ItemGroup> GROUP_KEY =
            RegistryKey.of(RegistryKeys.ITEM_GROUP, Implants.id("main"));

    private ModItems() {}

    private static Item register(String name) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Implants.id(name));
        // maxCount(1) is required by the slot / shift-click logic.
        Item item = new ImplantItem(new Item.Settings().registryKey(key).maxCount(1));
        return Registry.register(Registries.ITEM, key, item);
    }

    public static void init() {
        ItemGroup group = FabricItemGroup.builder()
                .icon(() -> new ItemStack(TEST_IMPLANT))
                .displayName(Text.translatable("itemGroup.implants.main"))
                .entries((context, entries) -> entries.add(TEST_IMPLANT))
                .build();
        Registry.register(Registries.ITEM_GROUP, GROUP_KEY, group);
    }
}
