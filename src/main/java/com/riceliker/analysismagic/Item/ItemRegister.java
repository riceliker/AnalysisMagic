package com.riceliker.analysismagic.Item;

import com.riceliker.analysismagic.Block.BlockRegister;

import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static com.riceliker.analysismagic.AnalysisMagic.MODID;

public class ItemRegister {
    public static final DeferredRegister<Item> deferred_register = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final RegistryObject<Item> item_enrichment_core = deferred_register.register("enrichment_core", () -> new Item(
        new Item.Properties()
    ));
    public static final RegistryObject<Item> item_enrichment_core_ore = deferred_register.register("enrichment_core_ore", () -> new BlockItem(
        BlockRegister.block_enrichment_core_ore.get(),
        new Item.Properties()
    ));
    public static final RegistryObject<Item> item_enrichment_core_block = deferred_register.register("enrichment_core_block", () -> new BlockItem(
        BlockRegister.block_enrichment_core_block.get(),
        new Item.Properties()
    ));
    public static final RegistryObject<Item> item_power_crystal_machine = deferred_register.register("power_crystal_machine", () -> new BlockItem(
        BlockRegister.block_power_crystal_machine.get(),
        new Item.Properties()
    ));
    public static final RegistryObject<Item> item_power_battery1 =  deferred_register.register("power_battery1", () -> new PowerChargeableItem() {
        @Override
        public int getMaxCapacity()  {
            return 100;
        }
    });
    public static final RegistryObject<Item> item_power_battery2 =  deferred_register.register("power_battery2", () -> new PowerChargeableItem() {
        @Override
        public int getMaxCapacity()  {
            return 400;
        }
    });
    public static final RegistryObject<Item> item_power_battery3 =  deferred_register.register("power_battery3", () -> new PowerChargeableItem() {
        @Override
        public int getMaxCapacity()  {
            return 1600;
        }
    });
    public static final RegistryObject<Item> item_power_battery4 =  deferred_register.register("power_battery4", () -> new PowerChargeableItem() {
        @Override
        public int getMaxCapacity()  {
            return 12800;
        }
    });

    public static final RegistryObject<Item> item_fireball_magic_wand =  deferred_register.register("fireball_magic_wand", FireballMagicWand::new);

    public static final List<RegistryObject<Item>> main_items = List.of(
        item_enrichment_core, item_enrichment_core_ore, item_enrichment_core_block,
        item_power_crystal_machine,
        item_power_battery1, item_power_battery2, item_power_battery3, item_power_battery4,
        item_fireball_magic_wand
    );

    public static final RegistryObject<Item> item_empty_script = deferred_register.register("empty_script", () -> new Item(
        new Item.Properties()
    ));

    public static final List<RegistryObject<Item>> script_items = List.of(
        item_empty_script
    );
}