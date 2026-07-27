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

package ru.BouH_.hook.both;

import net.minecraft.util.MathHelper;
import ru.BouH_.optimization.math.RivensMath;
import ru.hook.asm.Hook;
import ru.hook.asm.ReturnCondition;

public class MathHook {
    @Hook(returnCondition = ReturnCondition.ALWAYS)
    public static double sin(Math math, double a) {
        return RivensMath.sin(a);
    }

    @Hook(returnCondition = ReturnCondition.ALWAYS)
    public static double cos(Math math, double a) {
        return RivensMath.cos(a);
    }

    @Hook(returnCondition = ReturnCondition.ALWAYS)
    public static float sin(MathHelper mathHelper, float a) {
        return RivensMath.sin(a);
    }

    @Hook(returnCondition = ReturnCondition.ALWAYS)
    public static float cos(MathHelper mathHelper, float a) {
        return RivensMath.cos(a);
    }
}
