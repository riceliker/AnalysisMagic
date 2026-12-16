package com.riceliker.analysismagic.Item.Fireball;

import com.riceliker.analysismagic.Entity.MagicFireBall;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

import java.util.Optional;

public abstract class SnipeFireballScript extends FireballScriptItem {
    public SnipeFireballScript() {
        super();
    }

    @Override
    public void hitEntity(MagicFireBall<?> ball, Entity entity, Entity owner) {
        Optional<Player> is_player = (owner instanceof Player player)? Optional.of(player): Optional.empty();
        if (entity instanceof LivingEntity lv) {
            if (is_player.isPresent()) {
                lv.hurt(ball.damageSources().playerAttack(is_player.get()), getDamage());
            } else {
                lv.hurt(ball.damageSources().magic(), getDamage());
            }
        }
    }

    @Override
    public void hitBlock(MagicFireBall<?> ball) {

    }

    public abstract int getDamage();
}

