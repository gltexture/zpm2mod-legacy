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
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import ru.BouH_.entity.particle.EntityParticleColoredCloud;
import ru.BouH_.entity.particle.EntityParticleFlame;
import ru.BouH_.entity.projectile.EntityRocketZPBase;
import ru.BouH_.fun.rockets.base.EntityDefenceRocketZp;
import ru.BouH_.fun.rockets.base.EntityDetectableRocketZp;
import ru.BouH_.utils.ExplosionUtils;

import java.util.HashSet;
import java.util.Set;

public class EntityIglaRocket extends EntityDefenceRocketZp {
    public static final Set<Class<? extends EntityDetectableRocketZp>> rockets = new HashSet<>();

    static {
        rockets.add(EntityR27Rocket.class);
        rockets.add(EntityOvodRocket.class);
        rockets.add(EntityBastionRocket.class);
        rockets.add(EntityJavelinRocket.class);
        rockets.add(EntityIskanderRocket.class);
        rockets.add(EntityKalibrRocket.class);
        rockets.add(EntityKalibrGuidedRocket.class);
        rockets.add(EntityX101Rocket.class);
        rockets.add(EntityGeran2.class);
    }

    public Entity entityToDestroy;

    public EntityIglaRocket(World p_i1776_1_) {
        super(p_i1776_1_);
    }

    public EntityIglaRocket(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_) {
        super(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_);
    }

    public EntityIglaRocket(World p_i1756_1_, EntityLivingBase p_i1756_2_, float p_i1756_3_) {
        super(p_i1756_1_, p_i1756_2_, 3.9f, p_i1756_3_);
    }

    public void explode() {
        ExplosionUtils.makeExplosion(this.worldObj, null, this, this.posX, this.posY + (double) (this.height / 16.0F), this.posZ, 2.0f, false, false, false);
        this.setDead();
    }

    @SideOnly(Side.CLIENT)
    public void spawnParticles() {
        int flameCount = 10;
        float flameScale = 2.0f;
        for (int i = 0; i < 2; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(this.worldObj, this.posX - this.motionX * 2.0f, this.posY - this.motionY * 2.0f, this.posZ - this.motionZ * 2.0f, -this.motionX * 0.2f, -this.motionY * 0.2f, -this.motionZ * 0.2f, new float[]{0.85f, 0.85f, 0.85f}, 1.5f));
        }
        for (int i = 0; i < flameCount; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleFlame(this.worldObj, this.posX - this.motionX, this.posY - this.motionY, this.posZ - this.motionZ, -this.motionX * 0.4f, -this.motionY * 0.4f, -this.motionZ * 0.4f, flameScale));
        }
    }

    public void onUpdate() {
        super.onUpdate();

        if (this.entityToDestroy != null && this.entityToDestroy.isEntityAlive()) {
            if (this.seekPunishment == 0) {
                if (!this.entityToDestroy.isDead && this.isCharging) {
                    if (this.getDistanceToEntity(this.entityToDestroy) <= 2.0f) {
                        if (this.entityToDestroy instanceof EntityRocketZPBase) {
                            ((EntityRocketZPBase) this.entityToDestroy).onImpact(null);
                        }
                        this.onImpact(null);
                    }
                    double plX = this.posX;
                    double plY = this.posY;
                    double plZ = this.posZ;

                    double atX = this.entityToDestroy.posX;
                    double atY = this.entityToDestroy.posY + this.entityToDestroy.getEyeHeight();
                    double atZ = this.entityToDestroy.posZ;

                    double d0 = atX - plX;
                    double d1 = atY - plY;
                    double d2 = atZ - plZ;

                    double d3 = MathHelper.sqrt_double(d0 * d0 + d2 * d2);
                    float f3 = (float) (Math.atan2(d2, d0) * 180.0D / Math.PI) - 90.0F;
                    float f4 = (float) (-(Math.atan2(d1, d3) * 180.0D / Math.PI));

                    this.rotationPitch = f4;
                    this.rotationYaw = f3;

                    this.motionX = -MathHelper.sin(this.rotationYaw / 180.0F * (float) Math.PI) * MathHelper.cos(this.rotationPitch / 180.0F * (float) Math.PI);
                    this.motionZ = MathHelper.cos(this.rotationYaw / 180.0F * (float) Math.PI) * MathHelper.cos(this.rotationPitch / 180.0F * (float) Math.PI);
                    this.motionY = -MathHelper.sin((this.rotationPitch + this.func_70183_g()) / 180.0F * (float) Math.PI);

                    this.setThrowableHeading(this.motionX, this.motionY, this.motionZ, 3.9f, 0.0f);
                } else {
                    if (this.ticksExisted >= 40) {
                        this.onImpact(null);
                    }
                }
            } else {
                if (this.seekPunishment-- == 1) {
                    this.onImpact(null);
                }
            }
        }
        if (this.worldObj.isRemote) {
            this.spawnParticles();
            this.playSound();
        }
    }

    public int getFinalPunishment() {
        return 41;
    }

    public void setInfo(Entity entityHit) {
        this.entityToDestroy = entityHit;
        if (entityHit instanceof EntityDetectableRocketZp) {
            EntityDetectableRocketZp rocketDetectable = (EntityDetectableRocketZp) entityHit;
            if (rocketDetectable.canBeDetected() && !rocketDetectable.isDetected()) {
                rocketDetectable.setDetected(this);
            }
        }
    }

    private float updateRotation(float p_75652_1_, float p_75652_2_, float p_75652_3_) {
        float f3 = MathHelper.wrapAngleTo180_float(p_75652_2_ - p_75652_1_);

        if (f3 > p_75652_3_) {
            f3 = p_75652_3_;
        }

        if (f3 < -p_75652_3_) {
            f3 = -p_75652_3_;
        }

        return p_75652_1_ + f3;
    }

    public int chargingTicks() {
        return 100;
    }

    protected float getGravityVelocity() {
        return 0.05f;
    }
}
