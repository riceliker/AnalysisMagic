package com.riceliker.analysismagic.BlockEntity;

import com.riceliker.analysismagic.AnalysisMagic;
import com.riceliker.analysismagic.Block.PowerCrystalMachine;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.riceliker.analysismagic.Block.BlockRegister.block_power_crystal_machine;

public class BlockEntityRegister {
    public static final DeferredRegister<BlockEntityType<?>> deferred_register =
        DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, AnalysisMagic.MODID);

    public static final RegistryObject<BlockEntityType<PowerCrystalMachineBE>> block_entity_power_crystal_machine =
        deferred_register.register("power_crystal_machine",
            () -> BlockEntityType.Builder.of(
                PowerCrystalMachineBE::new,
                block_power_crystal_machine.get()
            ).build(null));
}
