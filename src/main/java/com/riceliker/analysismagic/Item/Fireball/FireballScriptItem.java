package com.riceliker.analysismagic.Item.Fireball;

import com.riceliker.analysismagic.Entity.MagicFireBall;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;

public abstract class FireballScriptItem extends Item {
    public FireballScriptItem() {
        super(new Item.Properties().stacksTo(1));
    }
    public abstract void hitEntity(MagicFireBall ball, Entity entity, Entity owner);

    public abstract void hitBlock(MagicFireBall ball);

    public abstract float getSpeed();

    public abstract float powerCost();
}
