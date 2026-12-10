package com.riceliker.analysismagic.Menu;

import com.riceliker.analysismagic.Item.PowerChargeableItem;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class MagicWandMenu extends AbstractInventoryTemplateMenu {
    private final Slot battery_slot;
    public MagicWandMenu(int id, Inventory inventory, FriendlyByteBuf buffer) {
        this(id, inventory, buffer.readItem());
    }

    public MagicWandMenu(int id, Inventory inventory, ItemStack stack) {
        super(id, inventory, MenuRegister.magic_wood_menu.get());

        battery_slot = new Slot(new SimpleContainer(1), 0, 20, 20) {
            @Override
            public boolean mayPlace(@NotNull ItemStack stack) {
                return stack.getItem() instanceof PowerChargeableItem;
            }
        };
        if (battery_slot.hasItem()) {
            Item battery = (PowerChargeableItem)battery_slot.getItem().getItem();
        } else {

        }

        user_slots_list.add(battery_slot);

        int power = 1;
        int total_power = 2;
        Text battery_text = new Text(Component.translatable("gui.analysismagic.fireball_magic_wand_power_text", power, total_power, (int) (power / (float) total_power * 100)), 5, 40, 0);
        user_text_list.add(battery_text);
    }


}
