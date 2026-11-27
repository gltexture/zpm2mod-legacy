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

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;


import java.util.*;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;


import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class EliteArrow2 extends EntityArrow {
    private boolean landingEffectPlayed;
    private static final int MAX_PIERCE = 3;
    private int piercedEntities;
    private final Set<Integer> hitEntities = new HashSet<>();

    public EliteArrow2(World world) {
        super(world);
        this.setSize(0.5F, 0.5F);
    }

    public EliteArrow2(World world, EntityLivingBase shooter) {
        this(world, shooter, 1.6F);
    }

    public EliteArrow2(World world, EntityLivingBase shooter, float velocity) {
        super(world);
        this.setSize(0.5F, 0.5F);
        this.shootingEntity = shooter;

        this.setLocationAndAngles(shooter.posX, shooter.posY + shooter.getEyeHeight() - 0.1D, shooter.posZ, shooter.rotationYaw, shooter.rotationPitch);

        this.posX -= MathHelper.cos(this.rotationYaw / 180.0F * (float) Math.PI) * 0.16F;
        this.posY -= 0.1D;
        this.posZ -= MathHelper.sin(this.rotationYaw / 180.0F * (float) Math.PI) * 0.16F;

        this.setPosition(this.posX, this.posY, this.posZ);

        float yaw = this.rotationYaw;
        float pitch = this.rotationPitch;

        float x = -MathHelper.sin(yaw / 180.0F * (float) Math.PI) * MathHelper.cos(pitch / 180.0F * (float) Math.PI);
        float y = -MathHelper.sin(pitch / 180.0F * (float) Math.PI);
        float z = MathHelper.cos(yaw / 180.0F * (float) Math.PI) * MathHelper.cos(pitch / 180.0F * (float) Math.PI);

        this.setThrowableHeading(x, y, z, velocity, 1.0F);
    }

    public EliteArrow2(World world, double x, double y, double z) {
        super(world);
        this.setSize(0.5F, 0.5F);
        this.setPosition(x, y, z);
    }

    public void onUpdate()
    {
        this.onEntityUpdate();

        if (this.prevRotationPitch == 0.0F && this.prevRotationYaw == 0.0F)
        {
            float f = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            this.prevRotationYaw = this.rotationYaw = (float)(Math.atan2(this.motionX, this.motionZ) * 180.0D / Math.PI);
            this.prevRotationPitch = this.rotationPitch = (float)(Math.atan2(this.motionY, (double)f) * 180.0D / Math.PI);
        }

        Block block = this.worldObj.getBlock(this.field_145791_d, this.field_145792_e, this.field_145789_f);

        if (block.getMaterial() != Material.air)
        {
            block.setBlockBoundsBasedOnState(this.worldObj, this.field_145791_d, this.field_145792_e, this.field_145789_f);
            AxisAlignedBB axisalignedbb = block.getCollisionBoundingBoxFromPool(this.worldObj, this.field_145791_d, this.field_145792_e, this.field_145789_f);

            if (axisalignedbb != null && axisalignedbb.isVecInside(Vec3.createVectorHelper(this.posX, this.posY, this.posZ)))
            {
                this.inGround = true;
            }
        }

        if (this.arrowShake > 0)
        {
            --this.arrowShake;
        }

        if (this.inGround)
        {
            this.destroyWithSmoke();
        }
        else
        {
            ++this.ticksInAir;
            Vec3 vec31 = Vec3.createVectorHelper(this.posX, this.posY, this.posZ);
            Vec3 vec3 = Vec3.createVectorHelper(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
            MovingObjectPosition movingobjectposition = this.worldObj.rayTraceBlocks(vec31, vec3, false, true, false);
            vec31 = Vec3.createVectorHelper(this.posX, this.posY, this.posZ);
            vec3 = Vec3.createVectorHelper(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);

            if (movingobjectposition != null)
            {
                vec3 = Vec3.createVectorHelper(movingobjectposition.hitVec.xCoord, movingobjectposition.hitVec.yCoord, movingobjectposition.hitVec.zCoord);
            }

            List<EntityHit> hits = new ArrayList<>();

            List<Entity> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.addCoord(this.motionX, this.motionY, this.motionZ).expand(1.0D, 1.0D, 1.0D));

            for (Entity entity1 : list) {
                if (!entity1.canBeCollidedWith() || this.hitEntities.contains(entity1.getEntityId()) || (entity1 == this.shootingEntity && this.ticksInAir < 5)) {
                    continue;
                }

                AxisAlignedBB box = entity1.boundingBox.expand(0.3D, 0.3D, 0.3D);
                MovingObjectPosition intercept = box.calculateIntercept(vec31, vec3);

                if (intercept != null) {
                    double distance = vec31.distanceTo(intercept.hitVec);

                    if (distance <= (movingobjectposition != null ? vec31.distanceTo(movingobjectposition.hitVec) : Double.MAX_VALUE)) {
                        hits.add(new EntityHit(entity1, intercept.hitVec, distance));
                    }
                }
            }

            Collections.sort(hits, new Comparator<EntityHit>() {
                @Override
                public int compare(EntityHit a, EntityHit b) {
                    return Double.compare(a.distance, b.distance);
                }
            });

            if (!this.worldObj.isRemote) {
                for (EntityHit hit : hits) {
                    Entity target = hit.entity;
                    if (target.isDead || this.hitEntities.contains(target.getEntityId())) {
                        continue;
                    }

                    if (target instanceof EntityPlayer) {
                        EntityPlayer player = (EntityPlayer) target;

                        if (player.capabilities.disableDamage || this.shootingEntity instanceof EntityPlayer && !((EntityPlayer) this.shootingEntity).canAttackPlayer(player)) {
                            continue;
                        }
                    }

                    this.hitEntities.add(target.getEntityId());

                    float speed = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ);

                    int damage = MathHelper.ceiling_double_int(speed * this.damage);

                    if (this.getIsCritical()) {
                        damage += this.rand.nextInt(damage / 2 + 2);
                    }

                    DamageSource source = DamageSource.causeArrowDamage(this, this.shootingEntity != null ? this.shootingEntity : this);

                    if (this.isBurning() && !(target instanceof EntityEnderman)) {
                        target.setFire(5);
                    }

                    if (target.attackEntityFrom(source, damage)) {
                        if (target instanceof EntityLivingBase) {
                            EntityLivingBase living = (EntityLivingBase) target;
                            this.playSound("random.anvil_land", 0.8F, 2.0F);
                           // living.setArrowCountInEntity(living.getArrowCountInEntity() + 1);

                            if (this.knockbackStrength > 0) {
                                float horizontal = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
                                if (horizontal > 0.0F) {
                                    target.addVelocity(this.motionX * this.knockbackStrength * 0.6D / horizontal, 0.1D, this.motionZ * this.knockbackStrength * 0.6D / horizontal);
                                }
                            }

                            if (this.shootingEntity instanceof EntityLivingBase) {
                                EnchantmentHelper.func_151384_a(living, this.shootingEntity);
                                EnchantmentHelper.func_151385_b((EntityLivingBase) this.shootingEntity, living);
                            }
                        }


                        ++this.piercedEntities;

                        if (this.piercedEntities >= MAX_PIERCE) {
                            this.setPosition(hit.hitVec.xCoord, hit.hitVec.yCoord, hit.hitVec.zCoord);
                            this.destroyWithSmoke();
                            return;
                        }
                    }
                }
            }

            float f2;
            float f4;

            if (movingobjectposition != null)
            {
                if (movingobjectposition.entityHit != null)
                {
                    Entity target = movingobjectposition.entityHit;

                    if (this.hitEntities.contains(target.getEntityId()))
                    {
                        this.motionX *= 0.99D;
                        this.motionY *= 0.99D;
                        this.motionZ *= 0.99D;
                    }
                    else
                    {
                        f2 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ);

                        int k = MathHelper.ceiling_double_int((double)f2 * this.damage);

                        if (this.getIsCritical())
                        {
                            k += this.rand.nextInt(k / 2 + 2);
                        }

                        DamageSource damagesource = DamageSource.causeArrowDamage(this, this.shootingEntity == null ? this : this.shootingEntity);

                        if (this.isBurning() && !(target instanceof EntityEnderman))
                        {
                            target.setFire(5);
                        }

                        if (target.attackEntityFrom(damagesource, (float)k))
                        {
                           if (this.worldObj.isRemote) {
                               this.spawnSmoke();
                           }
                            this.hitEntities.add(target.getEntityId());
                            this.piercedEntities++;

                            if (target instanceof EntityLivingBase)
                            {
                                EntityLivingBase entitylivingbase = (EntityLivingBase)target;

                                if (!this.worldObj.isRemote)
                                {
                                 //   entitylivingbase.setArrowCountInEntity(entitylivingbase.getArrowCountInEntity() + 1);
                                }

                                if (this.knockbackStrength > 0)
                                {
                                    f4 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);

                                    if (f4 > 0.0F)
                                    {
                                        target.addVelocity(this.motionX * (double)this.knockbackStrength * 0.6000000238418579D / (double)f4, 0.1D, this.motionZ * (double)this.knockbackStrength * 0.6000000238418579D / (double)f4);
                                    }
                                }

                                if (this.shootingEntity instanceof EntityLivingBase)
                                {
                                    EnchantmentHelper.func_151384_a(entitylivingbase, (EntityLivingBase)this.shootingEntity
                                    );

                                    EnchantmentHelper.func_151385_b((EntityLivingBase)this.shootingEntity, entitylivingbase
                                    );
                                }

                                if (this.shootingEntity != null && target != this.shootingEntity && target instanceof EntityPlayer && this.shootingEntity instanceof EntityPlayerMP) {
                                    ((EntityPlayerMP)this.shootingEntity).playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(6, 0.0F)
                                    );
                                }
                            }


                            if (this.piercedEntities >= MAX_PIERCE)
                            {
                                this.destroyWithSmoke();
                                return;
                            }
                        }
                        else
                        {
                            this.motionX *= -0.10000000149011612D;
                            this.motionY *= -0.10000000149011612D;
                            this.motionZ *= -0.10000000149011612D;

                            this.rotationYaw += 180.0F;
                            this.prevRotationYaw += 180.0F;
                            this.ticksInAir = 0;
                        }
                    }
                }
                else
                {
                    this.destroyWithSmoke();
                    return;
                }
            }

           // if (this.getIsCritical())
            {
                for (int i = 0; i < 4; ++i)
                {
                    this.worldObj.spawnParticle("crit", this.posX + this.motionX * (double)i / 4.0D, this.posY + this.motionY * (double)i / 4.0D, this.posZ + this.motionZ * (double)i / 4.0D, -this.motionX, -this.motionY + 0.2D, -this.motionZ);
                }
            }

            this.posX += this.motionX;
            this.posY += this.motionY;
            this.posZ += this.motionZ;
            f2 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            this.rotationYaw = (float)(Math.atan2(this.motionX, this.motionZ) * 180.0D / Math.PI);

            for (this.rotationPitch = (float)(Math.atan2(this.motionY, (double)f2) * 180.0D / Math.PI); this.rotationPitch - this.prevRotationPitch < -180.0F; this.prevRotationPitch -= 360.0F)
            {
                ;
            }

            while (this.rotationPitch - this.prevRotationPitch >= 180.0F)
            {
                this.prevRotationPitch += 360.0F;
            }

            while (this.rotationYaw - this.prevRotationYaw < -180.0F)
            {
                this.prevRotationYaw -= 360.0F;
            }

            while (this.rotationYaw - this.prevRotationYaw >= 180.0F)
            {
                this.prevRotationYaw += 360.0F;
            }

            this.rotationPitch = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * 0.2F;
            this.rotationYaw = this.prevRotationYaw + (this.rotationYaw - this.prevRotationYaw) * 0.2F;
            float f3 = 0.99F;
            float f1 = 0.0125F;

            if (this.isInWater())
            {
                for (int l = 0; l < 4; ++l)
                {
                    f4 = 0.25F;
                    this.worldObj.spawnParticle("bubble", this.posX - this.motionX * (double)f4, this.posY - this.motionY * (double)f4, this.posZ - this.motionZ * (double)f4, this.motionX, this.motionY, this.motionZ);
                }

                f3 = 0.8F;
            }

            if (this.isWet())
            {
                this.extinguish();
            }

            this.motionX *= (double)f3;
            this.motionY *= (double)f3;
            this.motionZ *= (double)f3;
            this.motionY -= (double)f1;
            this.setPosition(this.posX, this.posY, this.posZ);
            this.doBlockCollisions();
        }
    }

    private void destroyWithSmoke()
    {
        if (!this.worldObj.isRemote)
        {
            this.worldObj.playSoundAtEntity(this, "random.anvil_land", 0.8F, 2.0F);
            this.worldObj.setEntityState(this, (byte)20);
            this.setDead();
        }
    }

    @Override
    public void handleHealthUpdate(byte id)
    {
        if (id == 20)
        {
            if (this.worldObj.isRemote)
            {
                for (int i = 0; i < 12; i++)
                {
                    this.worldObj.spawnParticle("smoke", this.posX + (this.rand.nextDouble() - 0.5D) * 0.3D, this.posY + (this.rand.nextDouble() - 0.5D) * 0.3D, this.posZ + (this.rand.nextDouble() - 0.5D) * 0.3D, 0.0D, 0.02D, 0.0D);
                }
            }

            return;
        }

        super.handleHealthUpdate(id);
    }

    private void spawnSmoke() {
        if (!this.worldObj.isRemote) return;
        this.worldObj.playSoundAtEntity(this, "random.anvil_land", 0.8F, 2.0F);
        for (int i = 0; i < 12; i++) {
            double offsetX = (this.rand.nextDouble() - 0.5D) * 0.25D;
            double offsetY = this.rand.nextDouble() * 0.25D;
            double offsetZ = (this.rand.nextDouble() - 0.5D) * 0.25D;

            this.worldObj.spawnParticle("smoke", this.posX + offsetX, this.posY + offsetY, this.posZ + offsetZ, 0.0D, 0.02D, 0.0D);
        }
    }

    private static class EntityHit {
        private final Entity entity;
        private final Vec3 hitVec;
        private final double distance;

        private EntityHit(Entity entity, Vec3 hitVec, double distance) {
            this.entity = entity;
            this.hitVec = hitVec;
            this.distance = distance;
        }
    }
}
