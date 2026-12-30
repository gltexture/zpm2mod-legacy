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

package ru.BouH_.utils;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import ru.BouH_.misc.ExplosionThermobaricZp;
import ru.BouH_.misc.ExplosionZp;
import ru.BouH_.world.generator.cities.SpecialGenerator;
import ru.BouH_.world.type.WorldTypePhysZp;
import ru.hook.helper.ModHookLoader;

// BUGGY CRASHY COMPAT CLASS
public class ExplosionUtils {

    public static void makeExplosion(World world, EntityPlayer player, Entity entity, double posX, double posY, double posZ, float scale, boolean isFlaming, boolean isSmoking, boolean doExplosionB) {
        Explosion explosion;
        if (ModHookLoader.BNB_LIBRARY_LOADED && ENABLE_PHYSICS(world)) {
            explosion = new Explosion(world, entity, posX, posY + (double) (entity.height / 16.0F), posZ, scale);
            doExplosionB = true;
        } else {
            explosion = new ExplosionZp(world, player, entity, posX, posY + (double) (entity.height / 16.0F), posZ, scale);
        }
        explosion.isFlaming = isFlaming;
        explosion.isSmoking = isSmoking;
        explosion.doExplosionA();
        if (doExplosionB) {
            explosion.doExplosionB(true);
        }
    }

    public static void makeExplosionThermobaric(World world, EntityPlayer player, Entity entity, double posX, double posY, double posZ, float scale, boolean doExplosionB) {
        Explosion explosion;
        if (ModHookLoader.BNB_LIBRARY_LOADED && ENABLE_PHYSICS(world)) {
            explosion = new Explosion(world, entity, posX, posY + (double) (entity.height / 16.0F), posZ, scale);
            doExplosionB = true;
        } else {
            explosion = new ExplosionThermobaricZp(world, player, entity, posX, posY + (double) (entity.height / 16.0F), posZ, scale);
        }
        explosion.isFlaming = true;
        explosion.isSmoking = true;
        explosion.doExplosionA();
        if (doExplosionB) {
            explosion.doExplosionB(true);
        }
    }

    public static boolean ENABLE_PHYSICS(World world) {
        return !world.getGameRules().getGameRuleBooleanValue("disableBlockPhysics") && (SpecialGenerator.getTerType(world) instanceof WorldTypePhysZp);
    }
}