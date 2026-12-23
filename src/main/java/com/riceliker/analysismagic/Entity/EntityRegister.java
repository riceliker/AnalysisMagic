package com.riceliker.analysismagic.Entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.riceliker.analysismagic.AnalysisMagic.MODID;

public class EntityRegister {
    public static final DeferredRegister<EntityType<?>> deferred_register = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);

    public static final RegistryObject<EntityType<MagicFireBall>> magic_fireball = deferred_register.register("magic_fireball",
        () -> EntityType.Builder.<MagicFireBall>of(MagicFireBall::new, MobCategory.MISC)
            .sized(0.2F, 0.2F)
            .build("magic_fireball")
    );

    public static final RegistryObject<EntityType<FlyingBroomstick>> flying_broomstick = deferred_register.register("flying_broomstick",
        () -> EntityType.Builder.of(FlyingBroomstick::new, MobCategory.MISC)
            .sized(1F, 0.5F)
            .build("flying_broomstick")
    );

    public static final RegistryObject<EntityType<AuthorRiceliker>> author_riceliker = deferred_register.register("author_riceliker",
        () -> EntityType.Builder.of(AuthorRiceliker::new, MobCategory.MISC)
            .sized(1F, 1F)
            .build("author_riceliker")
    );

    public static void onEntityAttributeCreate(EntityAttributeCreationEvent event)
    {
        event.put(EntityRegister.flying_broomstick.get(), FlyingBroomstick.attributes.build());
        event.put(EntityRegister.author_riceliker.get(), AuthorRiceliker.attributes.build());
    }
}
