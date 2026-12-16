package com.riceliker.analysismagic.Item.Fireball;

import com.riceliker.analysismagic.Entity.MagicFireBall;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.Optional;

public class EmptyScript extends FireballScriptItem {
    public EmptyScript() {
        super();
    }

    @Override
    public void hitEntity(MagicFireBall<?> ball, Entity entity, Entity owner) {
        if (owner == null || entity == owner) {
            return;
        }
        if (entity.isAlliedTo(owner)) {
            return;
        }

        entity.hurt(ball.damageSources().magic(), 2);

        if (entity instanceof LivingEntity lv) {
            ball.doEnchantDamageEffects(lv, owner);
        }
        ball.discard();
    }

    @Override
    public void hitBlock(MagicFireBall<?> ball) {
        ball.discard();
    }

    @Override
    public float getSpeed() {
        return 4;
    }

    @Override
    public float powerCost() {
        return 0f;
    }
}
