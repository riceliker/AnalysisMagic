package com.riceliker.analysismagic.Item.Fireball;

import com.riceliker.analysismagic.Entity.MagicFireBall;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;

public class LighteningFireballScript extends FireballScriptItem{
    @Override
    public void hitEntity(MagicFireBall<?> ball, Entity entity, Entity owner) {
        this.hitBlock(ball);
    }

    @Override
    public void hitBlock(MagicFireBall<?> ball) {
        LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(ball.level());
        if (lightning != null) {
            lightning.moveTo(ball.getX(), ball.getY(), ball.getZ());
            ball.level().addFreshEntity(lightning);
        }
    }

    @Override
    public float getSpeed() {
        return 3;
    }

    @Override
    public float powerCost() {
        return 0.5f;
    }
}
