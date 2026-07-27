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

package ru.clientfixer.asm;

import ru.hook.minecraft.HookLibPlugin;

import java.util.HashMap;
import java.util.Map;

public class ASMHelper {
	public static Map<String, String> fieldMap = new HashMap<String, String>();
	public static Map<String, String> methodMap = new HashMap<String, String>();

	static {
		methodMap.put("net.minecraft.client.resources.Locale.isUnicode", "func_135025_a");
		methodMap.put("net.minecraft.client.Minecraft.getMinecraft", "func_71410_x");
		methodMap.put("net.minecraft.client.gui.FontRenderer.renderCharAtPos", "func_78278_a");
		methodMap.put("net.minecraft.client.gui.FontRenderer.renderStringAtPos", "func_78255_a");
		methodMap.put("net.minecraft.client.gui.FontRenderer.getCharWidth", "func_78263_a");
		methodMap.put("net.minecraft.client.Minecraft.startGame", "func_71384_a");
		fieldMap.put("net.minecraft.client.Minecraft.gameSettings", "field_71474_y");
		fieldMap.put("net.minecraft.client.settings.GameSettings.language", "field_74363_ab");
		fieldMap.put("net.minecraft.client.settings.GameSettings.forceUnicodeFont", "field_151455_aw");
	}

	public static String getField(String field) {
		return fieldMap.get(field);
	}

	public static String getMethod(String method) {
		return methodMap.get(method);
	}
}