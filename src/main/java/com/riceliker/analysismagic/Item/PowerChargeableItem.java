package com.riceliker.analysismagic.Item;

import com.riceliker.analysismagic.Entity.MagicFireBall;
import com.riceliker.analysismagic.Enum.MagicFireBallType;
import com.riceliker.analysismagic.Enum.MagicFireballDamage;
import com.riceliker.analysismagic.Menu.MagicWandMenu;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.NotNull;

public abstract class PowerChargeableItem extends Item {
    public PowerChargeableItem() {
        super(new Item.Properties());
    }

    public int getCapacity(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getInt("capacity");
    }

    public void setCapacity(ItemStack stack, int charge) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putInt("capacity", charge);
    }

    public abstract int getMaxCapacity();

    public boolean isFullCapacity(ItemStack stack) {
        return getMaxCapacity() == getCapacity(stack);
    }

    public boolean tryRemoveCharge(ItemStack stack, int charge) {
        int capacity = getCapacity(stack);
        if (charge >= capacity) {
            return false;
        } else {
            setCapacity(stack, capacity - charge);
            return true;
        }
    }

    public int tryAddCharge(ItemStack stack, int charge) {
        int capacity = getCapacity(stack);
        if (charge + capacity > getMaxCapacity()) {
            setCapacity(stack, getMaxCapacity());
            return charge - (getMaxCapacity() - capacity);
        } else {
            setCapacity(stack, capacity + charge);
            return 0;
        }
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && hand == InteractionHand.MAIN_HAND) {
            int capacity = getCapacity(stack);
            int max_capacity = getMaxCapacity();
            Component msg = Component.translatable("actionbar.analysismagic.battery_capacity", capacity, max_capacity, (int)(capacity/max_capacity));
            player.displayClientMessage(msg, true);
        }
        return InteractionResultHolder.success(stack);
    }

    public class PowerBattery1 extends PowerChargeableItem {
        @Override
        public int getMaxCapacity()  {
            return 100;
        }


    }
}
