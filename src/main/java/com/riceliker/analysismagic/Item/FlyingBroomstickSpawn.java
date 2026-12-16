package com.riceliker.analysismagic.Item;

import com.riceliker.analysismagic.Entity.EntityRegister;
import com.riceliker.analysismagic.Entity.FlyingBroomstick;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class FlyingBroomstickSpawn extends Item {
    public FlyingBroomstickSpawn() {
        super(new Properties().stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) {
            return InteractionResultHolder.pass(stack);
        }

        FlyingBroomstick broom = new FlyingBroomstick(EntityRegister.flying_broomstick.get(), level);
        broom.setPos(player.getX(), player.getY() + 1, player.getZ());
        broom.setYRot(player.getYRot());
        level.addFreshEntity(broom);

        stack.shrink(1);

        return InteractionResultHolder.success(stack);
    }
}
