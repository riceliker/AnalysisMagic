package com.riceliker.analysismagic.Menu;

import com.riceliker.analysismagic.BlockEntity.PowerCrystalMachineBE;
import com.riceliker.analysismagic.Item.PowerChargeableItem;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import static com.riceliker.analysismagic.Menu.MenuRegister.power_crystal_machine_menu;

public class PowerCrystalMachineMenu extends AbstractInventoryTemplateMenu {
    public final SimpleContainer machineInventory = new SimpleContainer(1);
    public Slot fuel_slot;

    public PowerCrystalMachineMenu(int id, Inventory inventory, FriendlyByteBuf buffer) {
        super(id, inventory, MenuRegister.power_crystal_machine_menu.get());
    }

    public PowerCrystalMachineMenu(int id, Inventory inventory, PowerCrystalMachineBE be) {
        super(id, inventory, power_crystal_machine_menu.get());

        fuel_slot = new Slot(new SimpleContainer(1), 0, 20, 20) {
            @Override
            public boolean mayPlace(@NotNull ItemStack stack) {
                return stack.getItem() instanceof PowerChargeableItem;
            }
        };
        user_slots_list.add(fuel_slot);

    }
}
