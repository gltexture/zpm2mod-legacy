/*
 *
 *  * zpm2mod-legacy
 *  * Copyright (C) 2026 gltexture
 *  *
 *  * This program is free software: you can redistribute it and/or modify
 *  * it under the terms of the GNU General Public License as published by
 *  * the Free Software Foundation, either version 3 of the License, or
 *  * (at your option) any later version.
 *  *
 *  * This program is distributed in the hope that it will be useful,
 *  * but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 *  * GNU General Public License for more details.
 *  *
 *  * You should have received a copy of the GNU General Public License
 *  * along with this program. If not, see <https://www.gnu.org/licenses/>.
 *
 */

package ru.BouH_.items.gun.render.modules.selector;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import ru.BouH_.items.gun.render.GunItemRender;
import ru.BouH_.items.gun.render.modules.gui.GuiModules;
import ru.BouH_.items.gun.render.slot.ModuleSection;
import ru.BouH_.items.gun.render.slot.SlotInfo;

import java.util.List;

// AT LEAST, I USED INTERFACE...
public class SelectorMouse implements ISelector {
    private final List<ModuleSection> moduleSectionList;
    private final GuiModules guiModules;
    public SlotInfo currentSlot;
    private ModuleSection currentSelectedSection = null;

    public SelectorMouse(List<ModuleSection> moduleSectionList) {
        this.moduleSectionList = moduleSectionList;
        this.guiModules = new GuiModules(this);
    }

    public void update() {
        float mouseX = this.guiModules.mouseX();
        float mouseY = this.guiModules.mouseY();
        this.currentSlot = this.getMouseSlot(mouseX, mouseY - 16);
        for (ModuleSection moduleSection : this.moduleSectionList) {
            if (this.currentSlot == moduleSection.getMainSlot() || moduleSection.getListToRender().contains(this.currentSlot)) {
                this.currentSelectedSection = moduleSection;
                break;
            }
        }
        if (GunItemRender.instance.isWatchingGun()) {
            if (Minecraft.getMinecraft().currentScreen != this.guiModules) {
                Minecraft.getMinecraft().displayGuiScreen(this.guiModules);
            }
        } else if (Minecraft.getMinecraft().currentScreen == this.guiModules) {
            this.stopSelecting(null);
            Minecraft.getMinecraft().displayGuiScreen(null);
        }
    }

    private boolean checkSlot(SlotInfo slotInfo, float x, float y) {
        return x > slotInfo.getPosX() && y > slotInfo.getPosY() && x < slotInfo.getPosX() + 16 && y < slotInfo.getPosY() + 16;
    }

    private SlotInfo getMouseSlot(float x, float y) {
        for (ModuleSection moduleSection : this.moduleSectionList) {
            SlotInfo slotInfo = null;
            if (this.checkSlot(moduleSection.getMainSlot(), x, y)) {
                slotInfo = moduleSection.getMainSlot();
            } else {
                for (SlotInfo slotInfo1 : moduleSection.getListToRender()) {
                    if (this.checkSlot(slotInfo1, x, y)) {
                        slotInfo = slotInfo1;
                    }
                }
            }
            if (slotInfo != null) {
                this.currentSelectedSection = moduleSection;
                return slotInfo;
            }
        }
        return null;
    }

    @Override
    public boolean isCurrentSlotIsEmpty() {
        if (this.currentSelectedSection != null && this.currentSlot == this.currentSelectedSection.getMainSlot()) {
            return this.currentSelectedSection.isAlwaysEmpty();
        }
        return false;
    }

    @Override
    public ModuleSection getCurrentModuleSection() {
        return this.currentSelectedSection;
    }

    @Override
    public SlotInfo getCurrentSlot() {
        return this.currentSlot;
    }

    public void startSelecting(ItemStack stack) {

    }

    public void stopSelecting(ItemStack stack) {
        this.currentSlot = null;
    }
}
