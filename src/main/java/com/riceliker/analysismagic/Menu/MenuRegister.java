package com.riceliker.analysismagic.Menu;

import com.riceliker.analysismagic.Block.PowerCrystalMachine;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.riceliker.analysismagic.AnalysisMagic.MODID;

public class MenuRegister {
    public static final DeferredRegister<MenuType<?>> deferred_register = DeferredRegister.create(ForgeRegistries.MENU_TYPES, MODID);

    public static final RegistryObject<MenuType<MagicWandMenu>> magic_wood_menu =
        deferred_register.register("magic_wood_menu",
            () -> IForgeMenuType.create(MagicWandMenu::new));

    public static final RegistryObject<MenuType<PowerCrystalMachineMenu>> power_crystal_machine_menu =
        deferred_register.register("power_crystal_machine_menu",
            ()-> IForgeMenuType.create(PowerCrystalMachineMenu::new));

    public static void bindMenuAndScreen(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(magic_wood_menu.get(), AbstractInventoryTemplateMenu.Screen<MagicWandMenu>::new);
            MenuScreens.register(power_crystal_machine_menu.get(), AbstractInventoryTemplateMenu.Screen<PowerCrystalMachineMenu>::new);
        });
    }
}
