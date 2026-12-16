package com.riceliker.analysismagic.Item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public abstract class PowerChargeableItem extends Item {
    public PowerChargeableItem() {
        super(new Item.Properties().stacksTo(1));
    }

    public abstract int getMaxCapacity();

    public int getCapacity(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getInt("capacity");
    }

    public void setCapacity(ItemStack stack, int charge) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putInt("capacity", charge);
    }

    public boolean isFullCapacity(ItemStack stack) {
        return getMaxCapacity() == getCapacity(stack);
    }

    public int removeAllCharge(ItemStack stack, int max_want) {
        int capacity = getCapacity(stack);
        if (capacity > max_want) {
            setCapacity(stack, capacity - max_want);
            return max_want;
        } else {
            setCapacity(stack, 0);
            return capacity;
        }

    }

    public boolean tryRemoveCharge(ItemStack stack, int charge) {
        int capacity = getCapacity(stack);
        if (charge >= capacity) {
            setCapacity(stack, capacity - charge);
            return true;
        } else {
            return false;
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
            Component msg = Component.translatable("actionbar.analysismagic.battery_capacity", capacity, max_capacity, (int)((float)capacity/max_capacity*100));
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
