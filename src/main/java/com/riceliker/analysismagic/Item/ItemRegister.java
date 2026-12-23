package com.riceliker.analysismagic.Item;

import com.riceliker.analysismagic.Block.BlockRegister;

import com.riceliker.analysismagic.Item.Fireball.*;
import com.riceliker.analysismagic.Utils.DupMap;
import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
            return 6400;
        }
    });

    public static final RegistryObject<Item> item_magic_ball_wand =  deferred_register.register("magic_ball_wand", () -> new MagicBallWand() {
        @Override
        public int getMaxCapacity()  {
            return 1600;
        }
    });
    public static final RegistryObject<Item> item_flying_broomstick_spawn = deferred_register.register("flying_broomstick_spawn", FlyingBroomstickSpawn::new);

    public static final RegistryObject<Item> item_author_riceliker = deferred_register.register("author_riceliker", () -> new BlockItem(
        BlockRegister.block_author_riceliker.get(),
        new Item.Properties()
    ));

    public static final List<RegistryObject<Item>> main_items = List.of(
        item_enrichment_core, item_enrichment_core_ore, item_enrichment_core_block,
        item_power_crystal_machine,
        item_power_battery1, item_power_battery2, item_power_battery3, item_power_battery4,
        item_magic_ball_wand, item_flying_broomstick_spawn,
        item_author_riceliker
    );

    public static final RegistryObject<Item> item_empty_script = deferred_register.register("empty_script", EmptyScript::new);

    public static final RegistryObject<Item> item_snipe_script1 = deferred_register.register("snipe_script1", FireballRegister.SnipeFireballScript1::new);

    public static final RegistryObject<Item> item_snipe_script2 = deferred_register.register("snipe_script2", FireballRegister.SnipeFireballScript2::new);

    public static final RegistryObject<Item> item_snipe_script3 = deferred_register.register("snipe_script3", FireballRegister.SnipeFireballScript3::new);

    public static final RegistryObject<Item> item_boob_script1 = deferred_register.register("boob_script1", FireballRegister.BoobFireballScript1::new);

    public static final RegistryObject<Item> item_boob_script2 = deferred_register.register("boob_script2", FireballRegister.BoobFireballScript2::new);

    public static final RegistryObject<Item> item_boob_script3 = deferred_register.register("boob_script3", FireballRegister.BoobFireballScript3::new);

    public static final RegistryObject<Item> item_lightning_script = deferred_register.register("lightning_script", LighteningFireballScript::new);

    public static final List<RegistryObject<Item>> script_items = List.of(
        item_empty_script,
        item_snipe_script1, item_snipe_script2, item_snipe_script3,
        item_boob_script1, item_boob_script2, item_boob_script3,
        item_lightning_script
    );

    public static DupMap<Integer, Item> getFireballMagicIdMap() {
        return DupMap.of(Map.of(
            0, item_empty_script.get(),
            1, item_snipe_script1.get(), 2, item_snipe_script2.get(), 3, item_snipe_script3.get(),
            4, item_boob_script1.get(), 5, item_boob_script2.get(), 6, item_boob_script3.get(),
            7, item_lightning_script.get()
        ));
    }
}