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

package ru.BouH_.items.gun.base;

import net.minecraft.client.resources.I18n;

import java.util.HashMap;
import java.util.Map;

public enum EnumFireModes {
    SAFE("safe", 0),
    SEMI("semi", 1),
    AUTO("auto", 2),
    LAUNCHER("launcher", 3);
    private static final Map<Integer, EnumFireModes> EFMMap = new HashMap<>();

    static {
        EnumFireModes[] enumModifiers = EnumFireModes.values();
        for (EnumFireModes enumModifier : enumModifiers) {
            EnumFireModes.EFMMap.put(enumModifier.getId(), enumModifier);
        }
    }

    private final String name;
    private final int id;

    EnumFireModes(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public static EnumFireModes getEnumFireMode(int id) {
        return EnumFireModes.EFMMap.get(id);
    }

    public String toString() {
        return this.name;
    }

    public int getId() {
        return this.id;
    }

    public String getTranslation() {
        return I18n.format("weapon.fireMode." + this.name);
    }
}
