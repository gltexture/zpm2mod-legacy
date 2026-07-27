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

package ru.BouH_.misc;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class MaterialZp extends Material {
    public static final Material wire = (new MaterialZp(MapColor.ironColor)).setRequiresTool();
    public static final Material stakes = (new MaterialZp(MapColor.ironColor)).setRequiresTool();

    public MaterialZp(MapColor p_i2116_1_) {
        super(p_i2116_1_);
    }
}
