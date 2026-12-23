package com.riceliker.analysismagic.BlockEntity;

import com.riceliker.analysismagic.Item.PowerChargeableItem;
import com.riceliker.analysismagic.Menu.PowerCrystalMachineMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PowerCrystalMachineBE extends BlockEntity implements MenuProvider, WorldlyContainer {
    public static final int max_store_power = 1600;

    /// Inventory:
    /// 0: fuel 1: battery
    public ItemStackHandler item_stack_handler = new ItemStackHandler(2)  {
        @Override
        public boolean isItemValid(int slot, @NotNull ItemStack stack) {
            if (slot == 0 && ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0) {
                return true;
            } else return slot == 1 && stack.getItem() instanceof PowerChargeableItem;
        }
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    public int item_count = 0;
    public int store_power = 0;
    public int burn_ticks = 0;
    public int battery_capacity = 0;
    public int max_capacity = 0;

    public ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> item_count;
                case 1 -> store_power;
                case 2 -> burn_ticks;
                case 3 -> battery_capacity;
                case 4 -> max_capacity;
                default -> 0;
            };
        }
        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> item_count = value;
                case 1 -> store_power = value;
                case 2 -> burn_ticks = value;
                case 3 -> battery_capacity = value;
                case 4 -> max_capacity = value;
                default -> {}
            }
        }
        @Override
        public int getCount() {
            return 5;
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
        tag.putInt("battery_capacity", battery_capacity);
        tag.putInt("max_capacity", max_capacity);
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag) {
        super.handleUpdateTag(tag);
        item_count = tag.getInt("item_count");
        store_power = tag.getInt("store_power");
        burn_ticks = tag.getInt("burn_ticks");
        battery_capacity = tag.getInt("battery_capacity");
        max_capacity = tag.getInt("max_capacity");
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("item_stack_handler", item_stack_handler.serializeNBT());
        tag.putInt("item_count", item_count);
        tag.putInt("store_power", store_power);
        tag.putInt("burn_ticks", burn_ticks);
        tag.putInt("battery_capacity", battery_capacity);
        tag.putInt("max_capacity", max_capacity);
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        super.load(tag);
        item_stack_handler.deserializeNBT(tag.getCompound("item_stack_handler"));
        item_count = tag.getInt("item_count");
        store_power = tag.getInt("store_power");
        burn_ticks = tag.getInt("burn_ticks");
        battery_capacity = tag.getInt("battery_capacity");
        max_capacity = tag.getInt("max_capacity");
    }

    public void tick() {
        /* battery logic */
        ItemStack battery_slot = item_stack_handler.getStackInSlot(1);
        if (!battery_slot.isEmpty() && battery_slot.getItem() instanceof PowerChargeableItem item) {
            store_power = item.tryAddCharge(battery_slot, store_power);
            this.battery_capacity = item.getCapacity(battery_slot);
            this.max_capacity = item.getMaxCapacity();
        } else {
            this.battery_capacity = 0;
            this.max_capacity = 0;
        }

        /* fuel logic */
        ItemStack fuel_stack = item_stack_handler.getStackInSlot(0);

        if (store_power < max_store_power && !fuel_stack.isEmpty()) {
            if (burn_ticks > 0) {
                burn_ticks--;
                store_power++;
                return;
            }
            burn_ticks = ForgeHooks.getBurnTime(fuel_stack, RecipeType.SMELTING) / 100;
            fuel_stack.shrink(1);
            item_count--;
        }
        this.data.set(0, item_count);
        this.data.set(1, store_power);
        this.data.set(2, burn_ticks);
        this.data.set(3, battery_capacity);
        this.data.set(4, max_capacity);
        setChanged();
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(item_stack_handler.getSlots());

        for (int i = 0; i < item_stack_handler.getSlots(); i++) {
            inventory.setItem(i, item_stack_handler.getStackInSlot(i));
        }

        if (this.level != null) {
            Containers.dropContents(this.level, this.worldPosition, inventory);
        }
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
        return new PowerCrystalMachineMenu(id, inventory, this, data);
    }

    /////////////////
    /// Container ///
    /////////////////

    @Override
    public int[] getSlotsForFace(Direction direction) {
        if (direction == Direction.UP) {
            return new int[]{0};
        }
        return new int[0];
    }

    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack stack, @Nullable Direction direction) {
        if (index == 0) {
            return ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0;
        }
        return false;
    }

    @Override
    public boolean canTakeItemThroughFace(int p_19239_, ItemStack stack, Direction direction) {
        return false;
    }

    @Override
    public int getContainerSize() {
        return item_stack_handler.getSlots();
    }

    @Override
    public boolean isEmpty() {
        return item_stack_handler.getStackInSlot(0).isEmpty()
            && item_stack_handler.getStackInSlot(1).isEmpty();
    }

    @Override
    public ItemStack getItem(int index) {
        return item_stack_handler.getStackInSlot(index);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack s = item_stack_handler.getStackInSlot(slot);
        if (s.isEmpty()) return ItemStack.EMPTY;
        int take = Math.min(amount, s.getCount());
        ItemStack res = s.copy();
        res.setCount(take);
        s.shrink(take);
        setChanged();
        return res;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return null;
    }

    @Override
    public void setItem(int index, ItemStack stack) {
        item_stack_handler.setStackInSlot(index,  stack.copy());
        setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void clearContent() {

    }
}
