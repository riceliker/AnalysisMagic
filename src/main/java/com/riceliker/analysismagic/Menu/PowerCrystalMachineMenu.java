package com.riceliker.analysismagic.Menu;

import com.riceliker.analysismagic.Block.BlockRegister;
import com.riceliker.analysismagic.BlockEntity.PowerCrystalMachineBE;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.SlotItemHandler;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;

import static com.riceliker.analysismagic.AnalysisMagic.MODID;
import static com.riceliker.analysismagic.Menu.MenuRegister.power_crystal_machine_menu;

public class PowerCrystalMachineMenu extends AbstractInventoryTemplateMenu {
    public PowerCrystalMachineBE entity;
    public ContainerData data;
    public Level level;

    public Slot fuel_slot;
    public Slot battery_slot;

    /* Client */
    public PowerCrystalMachineMenu(int id, Inventory inventory, FriendlyByteBuf buffer) {
        this(id, inventory, buffer.readBlockPos());
    }

    private PowerCrystalMachineMenu(int id, Inventory inventory, BlockPos pos) {
        super(id, inventory, power_crystal_machine_menu.get());
        this.level = inventory.player.level();
        this.entity = level.getBlockEntity(pos) instanceof PowerCrystalMachineBE be ? be : null;
        this.data = new SimpleContainerData(5);

        fuel_slot = new SlotItemHandler(new ItemStackHandler(2), 0, 20, 20);
        user_slots_list.add(fuel_slot);
        addSlot(fuel_slot);

        battery_slot = new SlotItemHandler(new ItemStackHandler(2), 1, 120, 20);
        user_slots_list.add(battery_slot);
        addSlot(battery_slot);

        addDataSlots(data);
    }

    /* Server */
    public PowerCrystalMachineMenu(int id, Inventory inventory, BlockEntity entity, ContainerData data) {
        super(id, inventory, power_crystal_machine_menu.get());

        this.level = inventory.player.level();

        this.entity = (PowerCrystalMachineBE) entity;

        fuel_slot = new SlotItemHandler(this.entity.item_stack_handler, 0, 20, 20);
        user_slots_list.add(fuel_slot);
        addSlot(fuel_slot);

        battery_slot = new SlotItemHandler(this.entity.item_stack_handler, 1, 120, 20);
        user_slots_list.add(battery_slot);
        addSlot(battery_slot);

        addDataSlots(data);
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return stillValid(
            ContainerLevelAccess.create(level, entity.getBlockPos()),
            player,
            BlockRegister.block_power_crystal_machine.get()
        );
    }

    @Override
    public ArrayList<Text> renderUserText() {

        ArrayList<Text> texts = new ArrayList<>();
        int power = this.data.get(1);
        int total_power = PowerCrystalMachineBE.max_store_power;
        texts.add(new Text(Component.translatable("gui.analysismagic.power_text", power, total_power, (int) (power / (float) total_power * 100)), 5, 40, 0));
        if (this.data.get(4) == 0) {
            texts.add(new Text(Component.translatable("gui.analysismagic.battery_text", 1, 1, 1), 5, 50, 0));
        } else {
            texts.add(new Text(Component.translatable("gui.analysismagic.battery_text", this.data.get(3), (int)((float)this.data.get(3)/this.data.get(4)*100)), 5, 50, 0));
        }
        return texts;
    }

    @Override
    public void userDraw(GuiGraphics gui, int x_offset, int y_offset) {
        gui.blit(AbstractInventoryTemplateMenu.Screen.arrow_large, x_offset + 40, y_offset + 20, 22, 15, 22, 15);
    }


}
