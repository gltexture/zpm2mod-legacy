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

package ru.BouH_.options.manage;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.opengl.GL11;
import ru.BouH_.options.SettingFloatBar;
import ru.BouH_.utils.RenderUtils;

@SideOnly(Side.CLIENT)
public class GuiSliderColorZp extends GuiButton {
    private final SettingFloatBar settingFloatBar;
    public boolean dragging;
    private double sliderValue;

    public GuiSliderColorZp(int p_i45017_1_, int p_i45017_2_, int p_i45017_3_, SettingFloatBar settingFloatBar, int r, int g, int b) {
        super(p_i45017_1_, p_i45017_2_, p_i45017_3_, 150, 20, "");
        this.sliderValue = 1.0F;
        this.settingFloatBar = settingFloatBar;
        this.sliderValue = settingFloatBar.normalizeValue(settingFloatBar.getValue());
        this.displayString = this.getText();
        this.packedFGColour = RenderUtils.rgb2hex(r, g, b);
    }

    public int getHoverState(boolean mouseOver) {
        return 0;
    }

    protected void mouseDragged(Minecraft mc, int mouseX, int mouseY) {
        if (this.visible) {
            if (this.dragging) {
                this.sliderValue = (double) (mouseX - (this.xPosition + 4)) / (this.width - 8);

                if (this.sliderValue < 0.0F) {
                    this.sliderValue = 0.0F;
                }

                if (this.sliderValue > 1.0F) {
                    this.sliderValue = 1.0F;
                }

                double f = this.settingFloatBar.denormalizeValue(this.sliderValue);
                this.settingFloatBar.performSetting(f);
                this.sliderValue = this.settingFloatBar.normalizeValue(f);
                this.displayString = this.getText();
            }

            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            this.drawTexturedModalRect(this.xPosition + (int) (this.sliderValue * (float) (this.width - 8)), this.yPosition, 0, 66, 4, 20);
            this.drawTexturedModalRect(this.xPosition + (int) (this.sliderValue * (float) (this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20);
        }
    }

    public boolean mousePressed(Minecraft mc, int mouseX, int mouseY) {
        if (super.mousePressed(mc, mouseX, mouseY)) {
            this.sliderValue = (double) (mouseX - (this.xPosition + 4)) / (this.width - 8);

            if (this.sliderValue < 0.0F) {
                this.sliderValue = 0.0F;
            }

            if (this.sliderValue > 1.0F) {
                this.sliderValue = 1.0F;
            }

            this.settingFloatBar.performSetting(this.settingFloatBar.denormalizeValue(this.sliderValue));
            this.displayString = this.getText();
            this.dragging = true;
            return true;
        } else {
            return false;
        }
    }

    private String getText() {
        return this.settingFloatBar.getTranslation() + ": " + (int) (100 * this.settingFloatBar.getValue());
    }

    public void mouseReleased(int mouseX, int mouseY) {
        this.dragging = false;
    }
}