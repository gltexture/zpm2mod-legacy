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
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityBreakingFX;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;
import ru.BouH_.Main;
import ru.BouH_.entity.particle.EntityParticleColoredCloud;
import ru.BouH_.init.ItemsZp;

// THE 999999s COPY OF THE SAME LOGIC! REMAKE TODO
// 2026: THATS RIGHT, IS STILL DO COPYING THE SAME CODE ONCE MORE, WHY SHOULD I CHANGE THE CORE ZP2 PROG DESIGN???
// FUTURE MODDERS, PLS REMASTER MY ENTITIES...
public class EntityBioWeapon extends EntityThrowableZPBase {
    public EntityBioWeapon(World world) {
        super(world);
    }

    public EntityBioWeapon(World world, double x, double y, double z) {
        super(world, x, y, z);
    }

    public EntityBioWeapon(World world, EntityLivingBase thrower, float speed) {
        this(world, thrower, speed, 10.0F);
    }

    public EntityBioWeapon(World world, EntityLivingBase thrower, float speed, float inac) {
        super(world, thrower, speed, inac);
    }

    @SideOnly(Side.CLIENT)
    public void spawnParticlesImpact(double x, double y, double z) {
        for (int i = 0; i < 42; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(this.worldObj, x, y, z, (Main.rand.nextGaussian() - this.motionX) * 0.05D, (Main.rand.nextGaussian() - this.motionY) * 0.05D + 0.1f, (Main.rand.nextGaussian() - this.motionZ) * 0.05D, new float[]{0.9F, 1.0F, 1.0F}, 1.2f - rand.nextFloat() * 0.4f));
        }
        for (int i = 0; i < 8; ++i) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityBreakingFX(this.worldObj, x, y, z, (Main.rand.nextGaussian() - this.motionX) * 0.05D, (Main.rand.nextGaussian() - this.motionY) * 0.05D + 0.1f, (Main.rand.nextGaussian() - this.motionZ) * 0.05D, ItemsZp.bio_weapon, 1));
        }
    }

    @SideOnly(Side.CLIENT)
    public void spawnParticles() {
        for (int i = 0; i < 2; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(this.worldObj, this.posX, this.posY, this.posZ, Main.rand.nextGaussian() * 0.05D, Main.rand.nextGaussian() * 0.05D, Main.rand.nextGaussian() * 0.05D, new float[]{0.9F, 1.0F, 1.0F}, 1.2F - this.rand.nextFloat() * 0.4F));
        }
    }

    @Override
    public void onUpdate() {
        super.onUpdate();

        if (this.ticksExisted > 2 && this.worldObj.isRemote) {
            this.spawnParticles();
        }
    }

    @Override
    protected void onImpact(MovingObjectPosition mop) {
        if (mop.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            if (!this.worldObj.isRemote) {
                this.worldObj.playSoundAtEntity(this, "random.fizz", 1.2F, 0.8F);
                this.worldObj.playSoundAtEntity(this, "dig.glass", 1F, 0.8F);
            }
        }
        else if (mop.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY) {
            Entity entity = mop.entityHit;
            if (entity != null && entity.isEntityAlive()) {
                if (!this.worldObj.isRemote) {
                    entity.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower() == null ? this : this.getThrower()), 1.0F);
                    this.worldObj.playSoundAtEntity(this, "dig.glass", 1F, 0.8F);
                }
            }
        }
        if (!this.worldObj.isRemote) {
            EntityBioWGasSource source = new EntityBioWGasSource(this.worldObj, mop.hitVec.xCoord, mop.hitVec.yCoord, mop.hitVec.zCoord);
            this.worldObj.spawnEntityInWorld(source);
        }
        else {
            this.spawnParticlesImpact(mop.hitVec.xCoord, mop.hitVec.yCoord, mop.hitVec.zCoord);
        }
        this.setDead();
    }
}
