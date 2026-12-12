package rul.nerfingotsmod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup NERF_INGOTS_MOD_ITEM_GROUP = Registry.register(Registries.ITEM_GROUP, 
        Identifier.of(NerfIngotsMod.MOD_ID, "nerf_ingots_mod_items"), 
        FabricItemGroup.builder()
        .icon(() -> new ItemStack(ModItems.IRON_INGOT_PILE))
        .displayName(Text.translatable("itemgroup.nerfingotsmod.nerf_ingots_mod_items"))
        .entries((displayContext, entries) -> 
        {
            entries.add(ModItems.IRON_NUGGET_PILE);
            entries.add(ModItems.IRON_INGOT_PILE);
            entries.add(ModItems.GOLD_NUGGET_PILE);
            entries.add(ModItems.GOLD_INGOT_PILE);
            entries.add(ModItems.COPPER_NUGGET);
            entries.add(ModItems.COPPER_NUGGET_PILE);
            entries.add(ModItems.COPPER_INGOT_PILE);
        })
        .build());
    
    public static void registerItemGroups() {}
}
