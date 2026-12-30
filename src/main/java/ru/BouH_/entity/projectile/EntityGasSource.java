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

package ru.BouH_.entity.projectile;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

import java.util.List;


public class EntityGasSource extends Entity {
    private static final int LIFETIME = 9600;
    public static final double GAS_RADIUS_X = 128.0D;
    public static final double GAS_RADIUS_Y = 48.0D;
    public static final double GAS_RADIUS_Z = 128.0D;

    public EntityGasSource(World world) {
        super(world);
        this.setSize(0.1F, 0.1F);
        this.noClip = true;
    }

    public EntityGasSource(World world, double x, double y, double z) {
        this(world);
        this.setPosition(x, y, z);
    }

    @Override
    protected void entityInit() {
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound nbt) {
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound nbt) {
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.ticksExisted >= LIFETIME) {
            this.setDead();
            return;
        }
        if (this.worldObj.isRemote) {
            return;
        }
        AxisAlignedBB gasAABB = AxisAlignedBB.getBoundingBox(
                this.posX - GAS_RADIUS_X,
                this.posY - GAS_RADIUS_Y,
                this.posZ - GAS_RADIUS_Z,
                this.posX + GAS_RADIUS_X,
                this.posY + GAS_RADIUS_Y,
                this.posZ + GAS_RADIUS_Z
        );
        List<EntityLivingBase> entities = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, gasAABB);
        for (EntityLivingBase entity : entities) {
            applyGasEffects(entity);
        }
    }

    // VERY VERY BAD
    private void applyGasEffects(EntityLivingBase entity) {
        entity.getEntityData().setBoolean("toxicSourceTriggerThisTick", true);
    }
}