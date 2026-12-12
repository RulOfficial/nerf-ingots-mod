package rul.nerfingotsmod;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(NerfIngotsMod.MOD_ID, name), item);
    }

    public static final Item IRON_NUGGET_PILE = registerItem("iron_nugget_pile", new Item(new Item.Settings()));
    public static final Item IRON_INGOT_PILE = registerItem("iron_ingot_pile", new Item(new Item.Settings()));

    public static final Item GOLD_NUGGET_PILE = registerItem("gold_nugget_pile", new Item(new Item.Settings()));
    public static final Item GOLD_INGOT_PILE = registerItem("gold_ingot_pile", new Item(new Item.Settings()));

    public static final Item COPPER_NUGGET_PILE = registerItem("copper_nugget_pile", new Item(new Item.Settings()));
    public static final Item COPPER_INGOT_PILE = registerItem("copper_ingot_pile", new Item(new Item.Settings()));

    public static final Item COPPER_NUGGET = registerItem("copper_nugget", new Item(new Item.Settings()));

    public static void registerModItems() {
        
    }
}
