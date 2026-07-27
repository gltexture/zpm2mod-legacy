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
import net.minecraft.world.World;
import ru.BouH_.entity.particle.EntityParticleColoredCloud;
import ru.BouH_.entity.particle.EntityParticleFlame;
import ru.BouH_.fun.rockets.base.EntityDetectableRocketZp;
import ru.BouH_.utils.ExplosionUtils;

public class EntityIskanderRocket extends EntityDetectableRocketZp {
    public EntityIskanderRocket(World p_i1776_1_) {
        super(p_i1776_1_);
    }

    public EntityIskanderRocket(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_) {
        super(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_);
    }

    public void explode() {
        ExplosionUtils.makeExplosion(this.worldObj, null, this, this.posX, this.posY + (double) (this.height / 16.0F), this.posZ, 32.0f, true, true, false);
        this.setDead();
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

    public void onUpdate() {
        super.onUpdate();
        if (this.isCharging) {
            if (this.ticksExisted >= 180) {
                if (this.motionY > -0.5f) {
                    this.motionY -= 0.1f;
                }
            } else {
                if (this.ticksExisted > 20) {
                    this.motionY *= 0.95f;
                }
            }
        }
        if (this.worldObj.isRemote) {
            if (this.isCharging) {
                this.spawnParticles();
            }
            this.playSound();
        }
    }

    public int chargingTicks() {
        return 60;
    }

    protected float getGravityVelocity() {
        return 0.1f;
    }
}
