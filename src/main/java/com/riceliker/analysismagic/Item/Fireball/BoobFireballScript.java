package com.riceliker.analysismagic.Item.Fireball;

import com.riceliker.analysismagic.Entity.MagicFireBall;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

public abstract class BoobFireballScript extends FireballScriptItem {
    public BoobFireballScript() {
        super();
    }

    @Override
    public void hitEntity(MagicFireBall<?> ball, Entity entity, Entity owner) {

    }

    @Override
    public void hitBlock(MagicFireBall<?> ball) {
        ball.level().explode(ball, ball.getX(), ball.getY(), ball.getZ(), getBoobLevel(), true, Level.ExplosionInteraction.TNT);
    }

    public abstract int getBoobLevel();
}
