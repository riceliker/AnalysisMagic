package com.riceliker.analysismagic.Block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.riceliker.analysismagic.AnalysisMagic.MODID;
import static net.minecraft.world.level.block.entity.BlockEntityType.*;

public class BlockRegister {
    public static final DeferredRegister<Block> deferred_register = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final RegistryObject<Block> block_enrichment_core_ore = deferred_register.register("enrichment_core_ore", () -> new Block(
        BlockBehaviour.Properties.of().mapColor(MapColor.STONE)
            .strength(2.0f, 6.0f)
            .requiresCorrectToolForDrops()
    ){
        @Override
        public ItemStack getCloneItemStack(BlockState state, HitResult hit, BlockGetter level, BlockPos pos, Player player) {
            return new ItemStack(this);
        }
    });
    public static final RegistryObject<Block> block_enrichment_core_block = deferred_register.register("enrichment_core_block", () -> new Block(
        BlockBehaviour.Properties.of().mapColor(MapColor.METAL)
            .strength(2.0f, 6.0f)
            .requiresCorrectToolForDrops()
    ){
        @Override
        public ItemStack getCloneItemStack(BlockState state, HitResult hit, BlockGetter level, BlockPos pos, Player player) {
            return new ItemStack(this);
        }
    });

    public static final RegistryObject<Block> block_power_crystal_machine = deferred_register.register("power_crystal_machine", () -> new PowerCrystalMachine(
        BlockBehaviour.Properties.of().mapColor(MapColor.STONE)
        .strength(2, 6)
        .requiresCorrectToolForDrops()
    ));

    public static final RegistryObject<Block> block_author_riceliker = deferred_register.register("author_riceliker", () -> new Block(
        BlockBehaviour.Properties.of().mapColor(MapColor.STONE)
            .strength(1, 1)
    ));
}
