package com.riceliker.analysismagic.CreativeModTab;

import com.riceliker.analysismagic.Item.ItemRegister;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import static com.riceliker.analysismagic.AnalysisMagic.MODID;

public class CreativeModeTabRegister {
    public static final DeferredRegister<CreativeModeTab> deferred_register = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final RegistryObject<CreativeModeTab> main_table = deferred_register.register("main_tab", () -> CreativeModeTab.builder()
        .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
        .title(Component.translatable("creativetab.analysismagic.main"))
        .icon(() -> ItemRegister.item_power_crystal_machine.get().getDefaultInstance())
        .displayItems((parameters, output) -> {
            for (var item : ItemRegister.main_items) {
                output.accept(item.get());
            }
        }).build());
    public static final RegistryObject<CreativeModeTab> script_table = deferred_register.register("script_tab", () -> CreativeModeTab.builder()
        .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
        .title(Component.translatable("creativetab.analysismagic.script"))
        .icon(() -> ItemRegister.item_empty_script.get().getDefaultInstance())
        .displayItems((parameters, output) -> {
            for (var item : ItemRegister.script_items) {
                output.accept(item.get());
            }
        }).build());
}
