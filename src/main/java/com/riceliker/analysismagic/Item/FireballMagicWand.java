package com.riceliker.analysismagic.Item;

import com.riceliker.analysismagic.Entity.MagicFireBall;
import com.riceliker.analysismagic.Enum.MagicFireBallType;
import com.riceliker.analysismagic.Enum.MagicFireballDamage;
import com.riceliker.analysismagic.Menu.MagicWandMenu;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class FireballMagicWand extends BowItem {
    public FireballMagicWand() {
        super(new Properties().durability(250));
    }

    public static MagicFireBallType getScriptType(ItemStack stack) {
        return MagicFireBallType.values()[stack.getOrCreateTag().getInt("script")];
    }

    public static void setScriptType(ItemStack stack, MagicFireBallType scriptType) {
        stack.getOrCreateTag().putInt("script", scriptType.value);
    }

    public static Optional<ItemStack> getBattery(ItemStack stack) {
        if (stack.getOrCreateTag().contains("battery", Tag.TAG_COMPOUND)) {
            ItemStack battery = ItemStack.of(stack.getOrCreateTag().getCompound("battery"));
            return Optional.of(battery);
        }
        return Optional.empty();
    }

    public static void setBattery(ItemStack stack, ItemStack battery) {
        CompoundTag root = stack.getOrCreateTag();
        CompoundTag batteryTag = new CompoundTag();
        battery.save(batteryTag);
        root.put("battery", batteryTag);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && hand == InteractionHand.OFF_HAND) {
            ServerPlayer sp = (ServerPlayer) player;
            NetworkHooks.openScreen(sp, new SimpleMenuProvider(
                (id, inv, p) -> new MagicWandMenu(id, inv, stack),
                Component.translatable("gui.analysismagic.fireball_magic_wand_component")
            ), buf -> buf.writeItem(stack));
        } else {
            MagicFireBall.shoot(player, level, MagicFireBallType.Lance3, MagicFireballDamage.None);
        }
        return InteractionResultHolder.success(stack);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, @NotNull LivingEntity target, @NotNull LivingEntity attacker) {
        stack.hurtAndBreak(1, attacker, e -> e.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        return true;
    }
}
