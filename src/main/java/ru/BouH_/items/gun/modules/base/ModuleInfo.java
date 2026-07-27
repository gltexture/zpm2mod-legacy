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

package ru.BouH_.items.gun.modules.base;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import org.jetbrains.annotations.NotNull;

public class ModuleInfo {
    private final ItemModule mod;
    private final int xOffset;
    private final int yOffset;
    private boolean shouldBeRendered = true;

    public ModuleInfo(@NotNull ItemModule mod, int xOffset, int yOffset) {
        this.mod = mod;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }

    public ItemModule getMod() {
        return this.mod;
    }

    public void disableRendering() {
        this.shouldBeRendered = false;
    }

    public boolean isShouldBeRendered() {
        return this.shouldBeRendered;
    }

    @SideOnly(Side.CLIENT)
    public int getXOffset() {
        return this.xOffset;
    }

    @SideOnly(Side.CLIENT)
    public int getYOffset() {
        return this.yOffset;
    }
}
