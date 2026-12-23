package com.riceliker.analysismagic;

import com.riceliker.analysismagic.Block.BlockRegister;
import com.riceliker.analysismagic.BlockEntity.BlockEntityRegister;
import com.riceliker.analysismagic.Entity.AuthorRiceliker;
import com.riceliker.analysismagic.Entity.EntityRegister;
import com.riceliker.analysismagic.Entity.FlyingBroomstick;
import com.riceliker.analysismagic.Entity.MagicFireBall;
import com.riceliker.analysismagic.Item.ItemRegister;
import com.riceliker.analysismagic.CreativeModTab.CreativeModeTabRegister;

import com.riceliker.analysismagic.Menu.MenuRegister;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;


@Mod(AnalysisMagic.MODID)
public class AnalysisMagic
{
    @OnlyIn(Dist.CLIENT)
    public static class ClientRenderEvents {
        public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
            event.registerLayerDefinition(
                FlyingBroomstick.FlyingBroomstickModel.LAYER_LOCATION,
                FlyingBroomstick.FlyingBroomstickModel::createBodyLayer
            );
            event.registerLayerDefinition(
                AuthorRiceliker.Model.LAYER_LOCATION,
                AuthorRiceliker.Model::createBodyLayer
            );
        }

        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(
                EntityRegister.magic_fireball.get(),
                MagicFireBall.MagicFireBallRenderer::new
            );
            event.registerEntityRenderer(
                EntityRegister.flying_broomstick.get(),
                FlyingBroomstick.FlyingBroomstickRenderer::new
            );
            event.registerEntityRenderer(
                EntityRegister.author_riceliker.get(),
                AuthorRiceliker.Renderer::new
            );
        }
    }

    public static final String MODID = "analysismagic";

    public AnalysisMagic(FMLJavaModLoadingContext context)
    {
        IEventBus mod_event_bus = context.getModEventBus();

        BlockRegister.deferred_register.register(mod_event_bus);
        BlockEntityRegister.deferred_register.register(mod_event_bus);
        ItemRegister.deferred_register.register(mod_event_bus);

        CreativeModeTabRegister.deferred_register.register(mod_event_bus);
        MenuRegister.deferred_register.register(mod_event_bus);
        EntityRegister.deferred_register.register(mod_event_bus);

        mod_event_bus.addListener(ClientRenderEvents::registerLayers);
        mod_event_bus.addListener(ClientRenderEvents::registerRenderers);
        mod_event_bus.addListener(EntityRegister::onEntityAttributeCreate);

        MinecraftForge.EVENT_BUS.register(this);

        mod_event_bus.addListener(this::clientSetup);
    }

    private void clientSetup(FMLClientSetupEvent event)
    {
        MenuRegister.bindMenuAndScreen(event);
    }

}
