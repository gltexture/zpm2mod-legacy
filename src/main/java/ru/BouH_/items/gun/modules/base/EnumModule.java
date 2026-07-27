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

import net.minecraft.client.resources.I18n;

import java.util.HashMap;
import java.util.Map;

public enum EnumModule {
    SCOPE("scope"),
    BARREL("barrel"),
    UNDERBARREL("underbarrel");
    private static final Map<String, EnumModule> EMMap = new HashMap<>();

    static {
        EnumModule[] enumModifiers = EnumModule.values();
        for (EnumModule enumModifier : enumModifiers) {
            EnumModule.EMMap.put(enumModifier.toString(), enumModifier);
        }
    }

    private final String NBTName;

    EnumModule(String NBTName) {
        this.NBTName = NBTName;
    }

    public static EnumModule getEnumMod(String name) {
        return EnumModule.EMMap.get(name);
    }

    public String toString() {
        return this.NBTName;
    }

    public String getTranslation() {
        return I18n.format("weapon.mod." + this.NBTName);
    }
}
