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

import net.minecraft.launchwrapper.IClassTransformer;
import ru.hook.asm.HookClassTransformer;

public class ASMTransformer extends HookClassTransformer implements IClassTransformer {

	@Override
	public byte[] transform(String name, String transformedName, byte[] basicClass) {
		if (transformedName.equals("net.minecraft.client.resources.Locale")) {
			return FatRussianFont.patchLocale(basicClass);
		}
		if (transformedName.equals("net.minecraft.client.gui.FontRenderer")) {
			return FatRussianFont.patchFontRenderer(basicClass);
		}
		if (transformedName.equals("net.minecraft.client.Minecraft")) {
			return FatRussianFont.patchMinecraft(basicClass);
		}
		return basicClass;
	}
}