package com.riceliker.analysismagic.Item.Fireball;

import com.riceliker.analysismagic.Entity.MagicFireBall;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.RegistryObject;

public abstract class FireballScriptItem extends Item {
    public FireballScriptItem() {
        super(new Item.Properties().stacksTo(1));
    }
    public abstract void hitEntity(MagicFireBall<?> ball, Entity entity, Entity owner);

    public abstract void hitBlock(MagicFireBall<?> ball);

    public abstract float getSpeed();

    public abstract float powerCost();
}
