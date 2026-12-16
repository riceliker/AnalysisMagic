package com.riceliker.analysismagic.Menu;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class AbstractInventoryTemplateMenu extends AbstractContainerMenu {
    public static class Text {
        Component text;
        int x; int y; int color;
        public Text(Component text, int x, int y, int color) {
            this.text = text;
            this.x = x;
            this.y = y;
            this.color = color;
        }
    }

    public abstract void userDraw(GuiGraphics gui, int x_offset, int y_offset);

    public static ArrayList<Slot> user_slots_list = new ArrayList<>();
    public static ArrayList<Text> user_text_list = new ArrayList<>();

    public AbstractInventoryTemplateMenu(int id, Inventory inventory, MenuType<?> type) {
        super(type, id);

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 14 + row * 18 + 70));
            }
        }

        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(inventory, col, 8 + col * 18, 72 + 70));
        }
    }

    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int slotIndex) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return true;
    }

    public abstract ArrayList<Text> renderUserText();

    public static class Screen<T extends AbstractInventoryTemplateMenu> extends AbstractContainerScreen<T> {
        private static final ResourceLocation player_bag = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/container/inventory.png");
        private static final ResourceLocation item_cell = ResourceLocation.fromNamespaceAndPath("analysismagic", "textures/gui/item_cell.png");
        public  static final ResourceLocation arrow_large = ResourceLocation.fromNamespaceAndPath("analysismagic", "textures/gui/arrow_large.png");
        T menu;
        Component component;

        public Screen(T menu, Inventory inventory, Component component) {
            super(menu, inventory, component);
            this.imageWidth = 176;
            this.imageHeight = 166;
            this.menu = menu;
            this.component = component;
        }

        @Override
        protected void renderBg(GuiGraphics gui, float tick, int mouseX, int mouseY) {
            /* init */
            int x = getGuiLeft();
            int y = getGuiTop();
            gui.blit(player_bag, x, y, 0, 0, 176, 166, 256, 256);
            gui.fill(x + 4, y + 4, x + 172, y + 80, 0xffc6c6c6);
            menu.userDraw(gui, x, y);
            /* render slot */
            for (var slot : user_slots_list) {
                gui.blit(item_cell, x + slot.x, y + slot.y, 18, 18, 16, 16);
            }
        }

        @Override
        protected void renderLabels(GuiGraphics gui, int mouseX, int mouseY) {
            /* title */
            gui.drawString(this.font, this.component, 5, 5, 0, false);
            ArrayList<Text> text_list = this.menu.renderUserText();
            for (Text text : text_list) {
                gui.drawString(this.font, text.text, text.x, text.y, text.color, false);
            }
            renderTooltip(gui, mouseX - getGuiLeft(), mouseY - getGuiTop());
        }
    }
}
