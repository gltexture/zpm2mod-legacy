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
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityBreakingFX;
import net.minecraft.client.particle.EntityFlameFX;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import ru.BouH_.Main;
import ru.BouH_.entity.ai.ZPGlobalBlocksDestroyMemory;
import ru.BouH_.entity.particle.EntityParticleColoredCloud;
import ru.BouH_.entity.zombie.AZombieBase;
import ru.BouH_.gameplay.WorldManager;
import ru.BouH_.init.ItemsZp;
import ru.BouH_.utils.PluginUtils;


public class EntityFireThing extends EntityThrowableZPBase {
    public EntityFireThing(World p_i1776_1_) {
        super(p_i1776_1_);
    }

    public EntityFireThing(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_) {
        super(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_);
    }

    public EntityFireThing(World p_i1756_1_, EntityLivingBase p_i1756_2_, float p_i1756_3_) {
        this(p_i1756_1_, p_i1756_2_, p_i1756_3_, 10.0f);
    }

    public EntityFireThing(World p_i1756_1_, EntityLivingBase p_i1756_2_, float speed, float inac) {
        super(p_i1756_1_, p_i1756_2_, speed, inac);
    }

    @SideOnly(Side.CLIENT)
    public void spawnParticlesImpact(double x, double y, double z) {
        for (int i = 0; i < 16; ++i) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityBreakingFX(this.worldObj, x, y, z, (Main.rand.nextGaussian() - this.motionX) * 0.05D, (Main.rand.nextGaussian() - this.motionY) * 0.05D + 0.1f, (Main.rand.nextGaussian() - this.motionZ) * 0.05D, Items.fire_charge, 1));
        }
    }

    @SideOnly(Side.CLIENT)
    public void spawnParticles() {
        for (int i = 0; i < 4; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityFlameFX(this.worldObj, this.posX, this.posY, this.posZ, Main.rand.nextGaussian() * 0.05D, Main.rand.nextGaussian() * 0.05D, Main.rand.nextGaussian() * 0.05D));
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
        if (movingobjectposition.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY) {
            Entity entity = movingobjectposition.entityHit;
            if (entity != null && entity.isEntityAlive()) {
                if (!(this.getThrower() instanceof AZombieBase && entity instanceof AZombieBase)) {
                    if (!this.worldObj.isRemote) {
                        entity.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower() == null ? this : this.getThrower()), 1);

                        entity.setFire(5);

                        this.worldObj.playSoundAtEntity(this, "dig.stone", 1F, 0.8F);
                        if (!(entity instanceof EntityEnderman)) {
                            this.setDead();
                        }
                    }
                }
            }
        } else if (movingobjectposition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            int x = movingobjectposition.blockX;
            int y = movingobjectposition.blockY;
            int z = movingobjectposition.blockZ;

            Block inTile = this.worldObj.getBlock(movingobjectposition.blockX, movingobjectposition.blockY, movingobjectposition.blockZ);
            int hardness = (int) inTile.getBlockHardness(this.worldObj, movingobjectposition.blockX, movingobjectposition.blockY, movingobjectposition.blockZ);
            if (!this.worldObj.isRemote) {
                this.worldObj.playSoundAtEntity(this, "dig.stone", 1F, 0.8F);
                int fireX = x;
                int fireY = y;
                int fireZ = z;

                switch (movingobjectposition.sideHit) {
                    case 0: fireY--; break;
                    case 1: fireY++; break;
                    case 2: fireZ--; break;
                    case 3: fireZ++; break;
                    case 4: fireX--; break;
                    case 5: fireX++; break;
                }

                if (this.worldObj.isAirBlock(fireX, fireY, fireZ) && Blocks.fire.canPlaceBlockAt(this.worldObj, fireX, fireY, fireZ)) {
                    this.worldObj.setBlock(fireX, fireY, fireZ, Blocks.fire, 0, 3);
                }
                if (this.worldObj.getGameRules().getGameRuleBooleanValue("zombiesCanMine") || !(this.getThrower() instanceof AZombieBase)) {

                    if (!PluginUtils.isInPrivate2(worldObj, x, y, z)) {
                        ZPGlobalBlocksDestroyMemory memory = WorldManager.instance.getDestroyMemory(worldObj);
                        if (memory != null) {
                            memory.addProgress(this.worldObj, null, x, y, z, 8.0F, worldObj.difficultySetting == EnumDifficulty.HARD ? 10.0f : 1.0f, 36000);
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

    public boolean isBurning() {
        return true;
    }
}
