package com.riceliker.analysismagic.BlockEntity;

import com.riceliker.analysismagic.Block.BlockRegister;
import com.riceliker.analysismagic.Item.PowerChargeableItem;
import com.riceliker.analysismagic.Menu.PowerCrystalMachineMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PowerCrystalMachineBE extends BlockEntity implements WorldlyContainer, MenuProvider {
    public static final int max_store_power = 1600;
    /// Inventory:
    /// 0: fuel 1: battery
    public ItemStackHandler inventory = new ItemStackHandler(2);

    public int item_count = 0;
    public int store_power = 0;
    public int burn_ticks = 0;

    public ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> item_count;
                case 1 -> store_power;
                case 2 -> burn_ticks;
                default -> 0;
            };
        }
        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> item_count = value;
                case 1 -> store_power = value;
                case 2 -> burn_ticks = value;
                default -> {}
            }
        }
        @Override
        public int getCount() {
            return 3;
        }
    };

    ////////////////////
    /// Block Entity ///
    ////////////////////

    public PowerCrystalMachineBE(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.block_entity_power_crystal_machine.get(), pos, state);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag() {
        CompoundTag tag = super.getUpdateTag();
        tag.putInt("item_count", item_count);
        tag.putInt("store_power", store_power);
        tag.putInt("burn_ticks", burn_ticks);
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag) {
        super.handleUpdateTag(tag);
        item_count = tag.getInt("item_count");
        store_power = tag.getInt("store_power");
        burn_ticks = tag.getInt("burn_ticks");
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("inv", inventory.serializeNBT());
        tag.putInt("item_count", item_count);
        tag.putInt("store_power", store_power);
        tag.putInt("burn_ticks", burn_ticks);
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        super.load(tag);
        inventory.deserializeNBT(tag.getCompound("inv"));
        item_count = tag.getInt("item_count");
        store_power = tag.getInt("store_power");
        burn_ticks = tag.getInt("burn_ticks");
    }


    public void tick(Level level) {
        if (level == null || level.isClientSide) return;
        /* battery logic */
        ItemStack battery_slot = inventory.getStackInSlot(1);
        if (!battery_slot.isEmpty() && battery_slot.getItem() instanceof PowerChargeableItem item) {
            store_power = item.tryAddCharge(battery_slot, store_power);
        }

        /* fuel logic */
        ItemStack fuel_slot = inventory.getStackInSlot(0);
        if (store_power < max_store_power && !fuel_slot.isEmpty()) {
            if (burn_ticks > 0) {
                burn_ticks--;
                store_power++;
                return;
            }
            burn_ticks = fuel_slot.getItem().getBurnTime(fuel_slot, null) / 100;
            fuel_slot.setCount(fuel_slot.getCount() - 1);
        }
        setChanged();
    }

    /////////////////////////
    /// Worldly Container ///
    /////////////////////////

    @Override
    public int getContainerSize() {
        return 2;
    }

    @Override
    public boolean isEmpty() {
        return inventory.getStackInSlot(0).isEmpty();
    }

    @Override
    public @NotNull ItemStack getItem(int slot) {
        return inventory.getStackInSlot(slot);
    }

    @Override
    public @NotNull ItemStack removeItem(int slot, int count) {
        ItemStack current = inventory.getStackInSlot(slot);
        if (!current.isEmpty() && current.getItem() instanceof PowerChargeableItem item) {
            if (item.isFullCapacity(current)) {
                ItemStack out = inventory.extractItem(slot, count, false);
                if (!out.isEmpty()) {
                    setChanged();
                }
                return out;
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public @NotNull ItemStack removeItemNoUpdate(int slot) {
        return inventory.extractItem(slot, 1, false);
    }

    @Override
    public void setItem(int slot, @NotNull ItemStack stack) {
        inventory.setStackInSlot(slot, stack);
        setChanged();
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public void clearContent() {
        for (int i = 0; i < inventory.getSlots(); i++) {
            inventory.setStackInSlot(i, ItemStack.EMPTY);
        }
    }

    @Override
    public int @NotNull [] getSlotsForFace(@NotNull Direction direction) {
        if (direction == Direction.DOWN) {
            return new int[]{1};
        }
        return new int[]{0};
    }

    @Override
    public boolean canPlaceItemThroughFace(int p_19235_, @NotNull ItemStack stack, @Nullable Direction direction) {
        return stack.getItem() instanceof PowerChargeableItem;
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, @NotNull ItemStack stack, @NotNull Direction direction) {
        return !inventory.getStackInSlot(slot).isEmpty()
            && inventory.getStackInSlot(slot).getItem() instanceof PowerChargeableItem item
            && item.isFullCapacity(stack) && direction == Direction.DOWN;
    }

    /////////////////////
    /// Menu Provider ///
    /////////////////////
    @Override
    public @NotNull Component getDisplayName() {
        return Component.translatable("gui.analysismagic.power_crystal_machine_component");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int id, @NotNull Inventory inventory, @NotNull Player player) {
        return new PowerCrystalMachineMenu(id, inventory, this);
    }

}
