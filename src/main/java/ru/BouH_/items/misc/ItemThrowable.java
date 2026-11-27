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

package ru.BouH_.items.misc;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import ru.BouH_.entity.projectile.EntityThrowableZPBase;

import java.lang.reflect.InvocationTargetException;

public class ItemThrowable extends Item {
    private final Class<? extends Entity> throwable;
    private final float speed;
    private final float inaccuracy;

    public ItemThrowable(String unlocalizedName, Class<? extends Entity> throwable, float speed, float inaccuracy) {
        this.setUnlocalizedName(unlocalizedName);
        this.throwable = throwable;
        this.speed = speed;
        this.inaccuracy = inaccuracy;
    }

    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            if (player.getEntityData().getInteger("cdThrow") <= 0) {
                world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));
                --stack.stackSize;
                player.getEntityData().setInteger("cdThrow", 20);
                world.spawnEntityInWorld(this.getEntity(world, player));
            }
        }
        return stack;
    }

    // TODO REWORK THIS SHT
    protected EntityThrowableZPBase getEntity(World world, EntityPlayer player) {
        try {
            return (EntityThrowableZPBase) this.throwable.getConstructor(World.class, EntityLivingBase.class, float.class, float.class).newInstance(world, player, this.speed, this.inaccuracy);
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException |
                 NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
}
