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

import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityBreakingFX;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import ru.BouH_.ConfigZp;
import ru.BouH_.Main;
import ru.BouH_.entity.ai.ZPGlobalBlocksDestroyMemory;
import ru.BouH_.entity.particle.EntityParticleColoredCloud;
import ru.BouH_.entity.zombie.AZombieBase;
import ru.BouH_.gameplay.WorldManager;
import ru.BouH_.init.ItemsZp;
import ru.BouH_.network.NetworkHandler;
import ru.BouH_.network.packets.misc.PacketAcid;
import ru.BouH_.utils.PluginUtils;

// THE 999999s COPY OF THE SAME LOGIC! REMAKE TODO
public class EntityAcid extends EntityThrowableZPBase {
    public EntityAcid(World p_i1776_1_) {
        super(p_i1776_1_);
    }

    public EntityAcid(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_) {
        super(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_);
    }

    public EntityAcid(World p_i1756_1_, EntityLivingBase p_i1756_2_, float p_i1756_3_) {
        this(p_i1756_1_, p_i1756_2_, p_i1756_3_, 10.0f);
    }

    public EntityAcid(World p_i1756_1_, EntityLivingBase p_i1756_2_, float speed, float inac) {
        super(p_i1756_1_, p_i1756_2_, speed, inac);
    }

    @SideOnly(Side.CLIENT)
    public void spawnParticles() {
        for (int i = 0; i < 4; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(this.worldObj, this.posX, this.posY, this.posZ, Main.rand.nextGaussian() * 0.03D, Main.rand.nextGaussian() * 0.03D, Main.rand.nextGaussian() * 0.03D, new float[]{0.85f, 1.0f, 0.85f}, 1.2f - rand.nextFloat() * 0.4f));
        }
    }

    @SideOnly(Side.CLIENT)
    public void spawnParticlesImpact(double x, double y, double z) {
        for (int i = 0; i < 42; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(this.worldObj, x, y, z, (Main.rand.nextGaussian() - this.motionX) * 0.05D, (Main.rand.nextGaussian() - this.motionY) * 0.05D + 0.1f, (Main.rand.nextGaussian() - this.motionZ) * 0.05D, new float[]{0.85f, 1.0f, 0.85f}, 1.2f - rand.nextFloat() * 0.4f));
        }
        for (int i = 0; i < 8; ++i) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityBreakingFX(this.worldObj, x, y, z, (Main.rand.nextGaussian() - this.motionX) * 0.05D, (Main.rand.nextGaussian() - this.motionY) * 0.05D + 0.1f, (Main.rand.nextGaussian() - this.motionZ) * 0.05D, ItemsZp.acid, 1));
        }
    }

    public void onUpdate() {
        super.onUpdate();
        if (this.ticksExisted > 2 && this.worldObj.isRemote) {
            this.spawnParticles();
        }
    }

    @Override
    protected void onImpact(MovingObjectPosition movingobjectposition) {
        if (!this.worldObj.isRemote) {
            this.worldObj.playSoundAtEntity(this, "random.fizz", 1.2F, 0.9f + Main.rand.nextFloat() * 0.3f);
        }
        if (movingobjectposition.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY) {
            Entity entity = movingobjectposition.entityHit;
            if (entity != null && entity.isEntityAlive()) {
                if (!(this.getThrower() instanceof AZombieBase && entity instanceof AZombieBase)) {
                    if (!this.worldObj.isRemote) {
                        entity.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower() == null ? this : this.getThrower()), 1);
                        this.worldObj.playSoundAtEntity(this, "dig.glass", 1F, 0.8F);
                        if (ConfigZp.acidWorksInPrivates && !PluginUtils.isInPrivate(this)) {
                            entity.getEntityData().setInteger("acid", entity.getEntityData().getInteger("acid") + 50 + Main.rand.nextInt(26));
                            NetworkHandler.NETWORK.sendToAllAround(new PacketAcid(entity.getEntityId()), new NetworkRegistry.TargetPoint(entity.dimension, this.posX, this.posY, this.posZ, 256));
                        }
                        if (!(entity instanceof EntityEnderman)) {
                            this.setDead();
                        }
                    }
                }
            }
        } else if (movingobjectposition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            Block inTile = this.worldObj.getBlock(movingobjectposition.blockX, movingobjectposition.blockY, movingobjectposition.blockZ);
            int hardness = (int) inTile.getBlockHardness(this.worldObj, movingobjectposition.blockX, movingobjectposition.blockY, movingobjectposition.blockZ);
            if (!this.worldObj.isRemote) {
                this.worldObj.playSoundAtEntity(this, "dig.glass", 1F, 0.8F);
                if (this.worldObj.getGameRules().getGameRuleBooleanValue("zombiesCanMine") || !(this.getThrower() instanceof AZombieBase)) {
                    int x = movingobjectposition.blockX;
                    int y = movingobjectposition.blockY;
                    int z = movingobjectposition.blockZ;
                    if (!PluginUtils.isInPrivate2(worldObj, x, y, z)) {
                        ZPGlobalBlocksDestroyMemory memory = WorldManager.instance.getDestroyMemory(worldObj);
                        if (memory != null) {
                            memory.addProgress(this.worldObj, null, x, y, z, 64.0F, worldObj.difficultySetting == EnumDifficulty.HARD ? 10.0f : 1.0f, 36000);
                        }
                    }
                    inTile.onEntityCollidedWithBlock(worldObj, x, y, z, this);
                }
            } else {
                this.spawnParticlesImpact(movingobjectposition.hitVec.xCoord, movingobjectposition.hitVec.yCoord, movingobjectposition.hitVec.zCoord);
            }
            this.setDead();
        }
    }
}
