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

package ru.BouH_.gameplay.client;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import ru.BouH_.Main;
import ru.BouH_.utils.TraceUtils;

public class ItemChecker {
    public static int selectionTicks;
    public static EntityItem selectedItem;

    @SideOnly(Side.CLIENT)
    public static void updateItemPickingUp() {
        if (Main.settingsZp.pickUp_F.isFlag()) {
            Entity entity = TraceUtils.getMouseOver(EntityItem.class, 1.0f, 2.0f, 2.5f);
            if (entity != null) {
                EntityItem entityItem = (EntityItem) entity;
                if (entityItem.ticksExisted > 20) {
                    ItemChecker.selectedItem = entityItem;
                    ItemChecker.selectionTicks = 20;
                }
            } else {
                if (ItemChecker.selectionTicks > 0) {
                    ItemChecker.selectionTicks--;
                } else {
                    ItemChecker.selectedItem = null;
                }
            }
        } else {
            ItemChecker.selectedItem = null;
            ItemChecker.selectionTicks = 0;
        }
    }
}
