package com.riceliker.analysismagic.Item;

import com.riceliker.analysismagic.Entity.MagicFireBall;
import com.riceliker.analysismagic.Item.Fireball.FireballScriptItem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;


public abstract class MagicBallWand extends Item {
    public MagicBallWand() {
        super(new Properties().stacksTo(1));
    }

    public abstract int getMaxCapacity();

    public static float getBattery(ItemStack stack) {
        if (stack.getOrCreateTag().contains("battery", Tag.TAG_FLOAT)) {
            return stack.getOrCreateTag().getFloat("battery");
        }
        return -1;
    }

    public void setBattery(ItemStack stack, float value) {
        stack.getOrCreateTag().putFloat("battery", value);
    }
    /*
    *  If full, remain power will return
    * */
    public float addBattery(ItemStack stack, float value) {
        float old_battery = getBattery(stack);
        if (old_battery + value >= getMaxCapacity()) {
            setBattery(stack, getMaxCapacity());
            return value - (getMaxCapacity() - old_battery);
        } else {
            setBattery(stack, old_battery + value);
            return 0;
        }
    }

    public float removeBattery(ItemStack stack, float value) {
        float old_battery = getBattery(stack);
        if (old_battery > value) {
            setBattery(stack, old_battery - value);
            return old_battery - value;
        } else {
            return value;
        }
    }

    public boolean tryRemoveBattery(ItemStack stack, float value) {
        if (value == 0) return true;
        float old_battery = getBattery(stack);
        if (old_battery > value) {
            setBattery(stack, old_battery - value);
            return true;
        } else {
            return false;
        }
    }

    public static int getScriptId(ItemStack stack) {
        CompoundTag root = stack.getOrCreateTag();
        if (root.contains("script", Tag.TAG_INT)) {
            return root.getInt("script");
        }
        return -1;
    }

    public static void setScriptId(ItemStack stack, int id) {
        stack.getOrCreateTag().putInt("script", id);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        /* If script on offhand */
        if (player.getOffhandItem().getItem() instanceof FireballScriptItem item) {
            java.lang.Integer id = ItemRegister.getFireballMagicIdMap().getB(item);
            setScriptId(stack, Objects.requireNonNullElse(id, 0));
        }

        /* get script */
        int script_id = getScriptId(stack);
        Item _item = ItemRegister.getFireballMagicIdMap().getF(script_id);
        FireballScriptItem curr_script = _item instanceof FireballScriptItem ? (FireballScriptItem) _item : null;
        if (curr_script == null) {
            curr_script = (FireballScriptItem) ItemRegister.item_empty_script.get();
        }

        /* shoot and spend power */
        if (tryRemoveBattery(stack, curr_script.powerCost())) {
            MagicFireBall<?> fireball = new MagicFireBall<>(level, player, curr_script);
            fireball.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, curr_script.getSpeed(), 0.0F);
            if (!level.isClientSide) {
                level.addFreshEntity(fireball);
            }
        }

        /* If battery on offhand */
        if (player.getOffhandItem().getItem() instanceof PowerChargeableItem item) {
            int value = item.removeAllCharge(player.getOffhandItem(), getMaxCapacity() - (int)getBattery(stack));
            setBattery(stack, getBattery(stack) + value);
        }

        Component msg = Component.translatable("actionbar.analysismagic.magic_wand_capacity", (int)getBattery(stack), (int)getMaxCapacity(), (int)(getBattery(stack) / getMaxCapacity()), getScriptId(stack));
        player.displayClientMessage(msg, true);

        return InteractionResultHolder.success(stack);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, @NotNull LivingEntity target, @NotNull LivingEntity attacker) {
        stack.hurtAndBreak(1, attacker, e -> e.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        return true;
    }
}
