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

package ru.BouH_.items.armor;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import ru.BouH_.Main;

public class ItemArmorCamo extends net.minecraft.item.ItemArmor {
    private final int renderId;
    private final CamoType camoType;

    public ItemArmorCamo(String name, ArmorMaterial mat, int render, CamoType camoType, int id) {
        super(mat, render, id);
        this.renderId = render;
        this.camoType = camoType;
        this.setUnlocalizedName(name);
    }

    public CamoType getCamoType() {
        return this.camoType;
    }

    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
        String s = this.getUnlocalizedName();
        int i = s.indexOf("_");
        if (i == -1) {
            return Main.MODID + ":textures/armor/" + s.substring(5) + "_" + renderId + ".png";
        }
        return Main.MODID + ":textures/armor/" + s.substring(5, i) + "_" + renderId + ".png";
    }
}
