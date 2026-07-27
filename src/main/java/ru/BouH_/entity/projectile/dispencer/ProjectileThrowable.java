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

package ru.BouH_.entity.projectile.dispencer;

import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IProjectile;
import net.minecraft.world.World;
import ru.BouH_.entity.projectile.EntityThrowableZPBase;

import java.lang.reflect.InvocationTargetException;

public class ProjectileThrowable extends BehaviorProjectileDispense {
    private final Class<? extends Entity> throwable;

    public ProjectileThrowable(Class<? extends Entity> throwable) {
        this.throwable = throwable;
    }

    protected IProjectile getProjectileEntity(World par1World, IPosition par2IPosition) {
        return this.getEntity(par1World, par2IPosition);
    }

    @SuppressWarnings("unckecked")
    protected EntityThrowableZPBase getEntity(World world, IPosition par2IPosition) {
        try {
            return (EntityThrowableZPBase) this.throwable.getConstructor(World.class, double.class, double.class, double.class).newInstance(world, par2IPosition.getX(), par2IPosition.getY(), par2IPosition.getZ());
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException |
                 NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    protected float func_82500_b() {
        return 2.0F;
    }
}
