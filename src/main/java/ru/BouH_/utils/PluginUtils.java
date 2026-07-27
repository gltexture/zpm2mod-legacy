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

import cpw.mods.fml.relauncher.FMLLaunchHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

import java.lang.reflect.InvocationTargetException;

public class PluginUtils {
    public static boolean canDamage(Entity ent, Entity ent2) {
        if (FMLLaunchHandler.side().isServer()) {
            try {
                return !((boolean) Class.forName("com.gamerforea.eventhelper.util.EventUtils").getMethod("cantDamage", Entity.class, Entity.class).invoke(Class.forName("com.gamerforea.eventhelper.util.EventUtils").newInstance(), ent, ent2));
            } catch (NoSuchMethodException | ClassNotFoundException | InstantiationException | IllegalAccessException |
                     InvocationTargetException ignored) {
            }
        }
        return true;
    }

    public static boolean canBreak(EntityPlayer player, int x, int y, int z) {
        if (FMLLaunchHandler.side().isServer()) {
            try {
                return !((boolean) Class.forName("com.gamerforea.eventhelper.util.EventUtils").getMethod("cantBreak", EntityPlayer.class, int.class, int.class, int.class).invoke(Class.forName("com.gamerforea.eventhelper.util.EventUtils").newInstance(), player, x, y, z));
            } catch (NoSuchMethodException | ClassNotFoundException | InstantiationException | IllegalAccessException |
                     InvocationTargetException ignored) {
            }
        }
        return true;
    }

    public static boolean isInPrivate(Entity ent) {
        if (FMLLaunchHandler.side().isServer()) {
            try {
                return (boolean) Class.forName("com.gamerforea.eventhelper.util.EventUtils").getMethod("isInPrivate", Entity.class).invoke(Class.forName("com.gamerforea.eventhelper.util.EventUtils").newInstance(), ent);
            } catch (NoSuchMethodException | ClassNotFoundException | InstantiationException | IllegalAccessException |
                     InvocationTargetException ignored) {
            }
        }
        return false;
    }

    public static boolean isInPrivate2(World world, int x, int y, int z) {
        if (FMLLaunchHandler.side().isServer()) {
            try {
                return (boolean) Class.forName("com.gamerforea.eventhelper.util.EventUtils").getMethod("isInPrivate", World.class, int.class, int.class, int.class).invoke(Class.forName("com.gamerforea.eventhelper.util.EventUtils").newInstance(), world, x, y, z);
            } catch (NoSuchMethodException | ClassNotFoundException | InstantiationException | IllegalAccessException |
                     InvocationTargetException ignored) {
            }
        }
        return false;
    }
}
