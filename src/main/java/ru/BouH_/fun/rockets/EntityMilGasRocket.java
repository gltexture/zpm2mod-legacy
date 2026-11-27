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

package ru.BouH_.fun.rockets;


import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;
import ru.BouH_.Main;
import ru.BouH_.entity.particle.EntityParticleColoredCloud;
import ru.BouH_.entity.particle.EntityParticleFlame;
import ru.BouH_.entity.projectile.EntityGasSource;
import ru.BouH_.fun.rockets.base.EntityDetectableRocketZp;
import ru.BouH_.utils.SoundUtils;

import java.util.Random;


// WTF??? I PUT ENTITIES IN RANDOM PLACES???? FUCKING YES!!!!!
public class EntityMilGasRocket extends EntityDetectableRocketZp {
    public EntityMilGasRocket(World p_i1776_1_) {
        super(p_i1776_1_);
    }

    public EntityMilGasRocket(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_) {
        super(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_);
    }

    @Override
    public void onImpact(MovingObjectPosition hit) {
    }

    @Override
    public void setDead() {
        if (!this.isDead) {
            if (this.worldObj.isRemote) {
                spawnGasCloud(this.worldObj, this.posX, this.posY, this.posZ);
                SoundUtils.playClientSound(this.posX, this.posY, this.posZ, Main.MODID + ":explosion", 32.0f, 0.5F);
            }
        }
        super.setDead();
    }

    @Override
    public void explode() {
        if (!this.worldObj.isRemote) {
            EntityGasSource source = new EntityGasSource(this.worldObj, this.posX, 64, this.posZ);
            this.worldObj.spawnEntityInWorld(source);
        }
        this.setDead();
    }

    @SideOnly(Side.CLIENT)
    public static void spawnGasCloud(World world, double x, double y, double z) {
        Random random = world.rand;
        final float[] color = {
                0.20F,
                0.30F,
                0.08F
        };
        for (int i = 0; i < 460; i++) {
            double dx;
            double dy;
            double dz;
            double length;
            do {
                dx = random.nextDouble() * 2.0D - 1.0D;
                dy = random.nextDouble() * 2.0D - 1.0D;
                dz = random.nextDouble() * 2.0D - 1.0D;
                length = Math.sqrt(dx * dx + dy * dy + dz * dz);
            } while (length < 0.01D || length > 1.0D);
            dx /= length;
            dy /= length;
            dz /= length;
            double speed = 0.35D + random.nextDouble() * 0.4D;
            float scale = 8.0F + random.nextFloat() * 2.5F;
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(world, x, y, z, dx * speed, dy * speed, dz * speed, color, scale));
        }
    }

    @SideOnly(Side.CLIENT)
    public void spawnParticles() {
        float multiplier = Math.min((float) ((this.chargingTicks()) - this.ticksExisted) / this.chargingTicks(), 1.0f);
        int flameCount = (int) (10 * multiplier) + 1;
        float flameScale = (7.5f * multiplier) + 0.5f;
        for (int i = 0; i < 2; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(this.worldObj, this.posX - this.motionX * 2.0f, this.posY - this.motionY * 2.0f, this.posZ - this.motionZ * 2.0f, -this.motionX * 0.2f, -this.motionY * 0.2f, -this.motionZ * 0.2f, new float[]{0.85f, 0.85f, 0.85f}, 1.8f));
        }
        for (int i = 0; i < flameCount; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleFlame(this.worldObj, this.posX - this.motionX, this.posY - this.motionY, this.posZ - this.motionZ, -this.motionX * 0.6f, -this.motionY * 0.64f, -this.motionZ * 0.6f, flameScale));
        }
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.posY <= 102.0D) {
            this.explode();
            return;
        }
        this.motionY = -1.75f;
        if (this.worldObj.isRemote) {
            if (this.isCharging) {
                this.spawnParticles();
            }
            this.playSound();
        }
    }

    public int chargingTicks() {
        return 1200;
    }

    protected float getGravityVelocity() {
        return 0.1f;
    }
}
