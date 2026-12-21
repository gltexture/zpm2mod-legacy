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

package ru.BouH_.entity.ai;

import net.minecraft.command.IEntitySelector;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import ru.BouH_.ConfigZp;
import ru.BouH_.Main;
import ru.BouH_.entity.ieep.PlayerMiscData;
import ru.BouH_.entity.zombie.AZombieBase;
import ru.BouH_.gameplay.WorldManager;
import ru.BouH_.init.ItemsZp;
import ru.BouH_.items.armor.CamoType;
import ru.BouH_.items.armor.ItemArmorCamo;
import ru.BouH_.proxy.CommonProxy;
import ru.BouH_.utils.EntityUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AISpecialFindTarget extends AITargetZp {
    private static final Set<BiomeGenBase> forest = new HashSet<>();
    private static final Set<BiomeGenBase> winter = new HashSet<>();
    private static final Set<BiomeGenBase> sand = new HashSet<>();

    static {
        forest.add(BiomeGenBase.jungle);
        forest.add(BiomeGenBase.forest);
        forest.add(BiomeGenBase.jungleEdge);
        forest.add(BiomeGenBase.birchForest);
        forest.add(BiomeGenBase.birchForestHills);
        forest.add(BiomeGenBase.forestHills);
        forest.add(BiomeGenBase.roofedForest);
        forest.add(BiomeGenBase.jungleHills);
        forest.add(CommonProxy.biome_city);

        winter.add(CommonProxy.biome_military);
        winter.add(BiomeGenBase.coldBeach);
        winter.add(BiomeGenBase.coldTaiga);
        winter.add(BiomeGenBase.coldTaigaHills);
        winter.add(BiomeGenBase.frozenOcean);
        winter.add(BiomeGenBase.frozenRiver);
        winter.add(BiomeGenBase.iceMountains);
        winter.add(BiomeGenBase.icePlains);

        sand.add(CommonProxy.biome_rad1);
        sand.add(CommonProxy.biome_rad2);
        sand.add(CommonProxy.biome_industry);
        sand.add(BiomeGenBase.desert);
        sand.add(BiomeGenBase.desertHills);
        sand.add(BiomeGenBase.beach);
    }

    private final Class<? extends EntityLivingBase>[] targetClass;
    private final int normalFindDistance;
    private final int xrayFindDistance;
    private final IEntitySelector commonSelector;
    private final IEntitySelector xRaySelector;
    private final IEntitySelector helpWantingSelector;
    private EntityLivingBase targetEntity;

    public AISpecialFindTarget(AZombieBase p_i1665_1_, Class<? extends EntityLivingBase>[] p_i1665_2_, int normalFindDistance, int xrayFindDistance) {
        super(p_i1665_1_, false, false);
        this.targetClass = p_i1665_2_;
        int f1 = Math.max(normalFindDistance, xrayFindDistance);
        int f2 = xrayFindDistance;
        int i1 = this.taskOwner.worldObj.difficultySetting == EnumDifficulty.HARD ? 6 : 12;
        if (normalFindDistance > 12.0f) {
            f1 += (3 - Main.rand.nextInt(i1));
        }
        if (xrayFindDistance > 6.0f) {
            f2 += (3 - Main.rand.nextInt(i1));
        }
        this.normalFindDistance = f1;
        this.xrayFindDistance = f2;
        this.setMutexBits(1);
        this.commonSelector = new IEntitySelector() {
            public boolean isEntityApplicable(Entity entity) {
                return entity instanceof EntityLivingBase && AISpecialFindTarget.this.isSuitableTarget((EntityLivingBase) entity, true);
            }
        };
        this.xRaySelector = new IEntitySelector() {
            public boolean isEntityApplicable(Entity entity) {
                return entity.worldObj.getGameRules().getGameRuleBooleanValue("zombiesSeekXRay") && entity instanceof EntityLivingBase && AISpecialFindTarget.this.isSuitableTarget((EntityLivingBase) entity, false);
            }
        };
        this.helpWantingSelector = new IEntitySelector() {
            public boolean isEntityApplicable(Entity entity) {
                return entity instanceof AZombieBase && ((AZombieBase) entity).getAttackTarget() == null;
            }
        };
    }

    public boolean continueExecuting() {
        if (this.taskOwner.getAttackTarget() != null) {
            if (!this.taskOwner.getAttackTarget().isEntityAlive()) {
                this.taskOwner.setAttackTarget(null);
                return false;
            }
        }
        if (this.taskOwner.ticksExisted % 300 == 0) {
            if (Main.rand.nextBoolean()) {
                AZombieBase aZombieBase = (AZombieBase) this.getClosestEntity(this.taskOwner.worldObj, AZombieBase.class, this.helpWantingSelector, this.taskOwner.posX, this.taskOwner.posY, this.taskOwner.posZ, 16);
                if (aZombieBase != null) {
                    float rand = 1.0f;
                    if (this.taskOwner.getAttackTarget() instanceof EntityPlayer) {
                        rand = this.getRottenDefence(((EntityPlayer) this.taskOwner.getAttackTarget()));
                    }
                    if (Main.rand.nextFloat() <= rand) {
                        aZombieBase.setAttackTarget(this.taskOwner.getAttackTarget());
                    }
                }
            }
        }
        if (this.taskOwner.getAITarget() != null && this.taskOwner.getDistanceToEntity(this.taskOwner.getAITarget()) <= 24) {
            this.targetEntity = this.taskOwner.getAITarget();
            this.taskOwner.setRevengeTarget(null);
        } else {
            for (Class<? extends EntityLivingBase> entity : this.targetClass) {
                EntityLivingBase entityLivingBase = this.getClosestEntity(this.taskOwner.worldObj, entity, this.commonSelector, this.taskOwner.posX, this.taskOwner.posY, this.taskOwner.posZ, 6);
                if (entityLivingBase != null) {
                    this.targetEntity = entityLivingBase;
                }
            }
        }
        if (this.targetEntity != null && this.taskOwner.getAttackTarget() != this.targetEntity && (this.taskOwner.ticksExisted % 200 == 0 || this.taskOwner.getDistanceToEntity(this.targetEntity) <= 6)) {
            this.taskOwner.setAttackTarget(this.targetEntity);
            this.taskOwner.getNavigator().tryMoveToEntityLiving(this.targetEntity, 1.0f);
            return true;
        }
        return super.continueExecuting();
    }

    public boolean shouldExecute() {
        if (this.taskOwner.getAITarget() != null) {
            this.targetEntity = this.taskOwner.getAITarget();
            return true;
        }
        for (Class<? extends EntityLivingBase> entity : this.targetClass) {
            EntityLivingBase entityLivingBase = this.getClosestEntity(this.taskOwner.worldObj, entity, this.commonSelector, this.taskOwner.posX, this.taskOwner.posY, this.taskOwner.posZ, this.normalFindDistance * ConfigZp.zombieClearEyeMultiplier);
            if (entityLivingBase != null) {
                this.targetEntity = entityLivingBase;
                return true;
            }
            if (this.xrayFindDistance > 0) {
                entityLivingBase = this.getClosestEntity(this.taskOwner.worldObj, entity, this.xRaySelector, this.taskOwner.posX, this.taskOwner.posY, this.taskOwner.posZ, this.xrayFindDistance * ConfigZp.zombieXRayEyeMultiplier);
                if (entityLivingBase != null) {
                    this.targetEntity = entityLivingBase;
                    return true;
                }
            }
        }
        return false;
    }

    public void startExecuting() {
        this.taskOwner.setAttackTarget(this.targetEntity);
        super.startExecuting();
    }

    protected EntityLivingBase getClosestEntity(World world, Class<? extends EntityLivingBase> findClass, IEntitySelector selector, double x, double y, double z, double distance) {
        distance = Math.max(distance * WorldManager.Days7ExpProgression(world), distance * 0.3f);
        double d4 = -1.0D;
        EntityLivingBase entityLivingBase = null;
        AxisAlignedBB aabb = AxisAlignedBB.getBoundingBox(
                x - 48.0, y - 48.0, z - 48.0,
                x + 48.0, y + 48.0, z + 48.0
        );
        @SuppressWarnings("all")
        List<Entity> entities = world.getEntitiesWithinAABB(findClass, aabb);
        for (Entity entity : entities) {
            if (!(entity instanceof EntityLivingBase)) {
                continue;
            }
            EntityLivingBase living = (EntityLivingBase) entity;
            double maxDistance = distance;
            if (living instanceof EntityPlayer) {
                EntityPlayer player = (EntityPlayer) living;
                if (WorldManager.is7Night(world) && player.isPotionActive(CommonProxy.zpm)) {
                    maxDistance *= player.getActivePotionEffect(CommonProxy.zpm).getDuration() <= 16000 ? 2 : 48;
                } else {
                    double calcDist = distance + this.seekDistanceModifier(player);
                    calcDist *= this.getRottenDefence(player);
                    maxDistance *= MathHelper.clamp_double(calcDist, 2, 48);
                }
            }
            double d5 = living.getDistanceSq(x, y, z);
            if ((maxDistance < 0.0D || d5 < maxDistance * maxDistance) && (d4 == -1.0D || d5 < d4)) {
                if (selector.isEntityApplicable(living)) {
                    d4 = d5;
                    entityLivingBase = living;
                }
            }
        }
        return entityLivingBase;
    }

    private float getRottenDefence(EntityPlayer player) {
        float f = 1.0f;
        if (EntityUtils.isInArmor(player, null, ItemsZp.rotten_chestplate, null, null)) {
            f -= 0.25f;
        }
        if (EntityUtils.isInArmor(player, null, null, ItemsZp.rotten_leggings, null)) {
            f -= 0.25f;
        }
        if (EntityUtils.isInArmor(player, null, null, null, ItemsZp.rotten_boots)) {
            f -= 0.25f;
        }
        return f;
    }

    protected int seekDistanceModifier(EntityPlayer player) {
        int mod = 0;
        int loudness = PlayerMiscData.getPlayerData(player).getPlayerLoudness();
        int x = MathHelper.floor_double(player.posX);
        int z = MathHelper.floor_double(player.posZ);
        BiomeGenBase biomeGenBase = player.worldObj.getBiomeGenForCoords(x, z);
        if (this.isInCamo(player, CamoType.UNIVERSAL) || (AISpecialFindTarget.sand.contains(biomeGenBase) && this.isInCamo(player, CamoType.SAND)) || (AISpecialFindTarget.forest.contains(biomeGenBase) && this.isInCamo(player, CamoType.FOREST)) || (AISpecialFindTarget.winter.contains(biomeGenBase) && this.isInCamo(player, CamoType.WINTER))) {
            mod -= 32;
        } else if (EntityUtils.isInArmor(player, ItemsZp.balaclava, null, null, null)) {
            mod -= 4;
        } else if (EntityUtils.isInArmor(player, ItemsZp.pnv, null, null, null)) {
            mod += 4;
        }

        if (loudness == 0) {
            if (PlayerMiscData.getPlayerData(player).isLying()) {
                mod -= 16;
            } else if (player.isSneaking()) {
                mod -= 8;
            }
        }

        if (player.isPotionActive(26)) {
            if (player.isPotionActive(CommonProxy.zpm) && player.getActivePotionEffect(CommonProxy.zpm).getDuration() <= 16000) {
                mod -= 46;
            }
        }
        if (player.isSprinting()) {
            mod += 6;
        }
        if (player.isUsingItem()) {
            if (player.getHeldItem() != null && (player.getHeldItem().getItem() instanceof ItemFood)) {
                mod += 4;
            }
        }
        if (player.isBurning()) {
            mod += 4;
        }
        if (player.isPotionActive(28)) {
            mod += 8;
        }
        if (player.hurtResistantTime > 0) {
            mod += 4;
        }
        return mod + loudness;
    }

    private boolean isInCamo(EntityPlayer entityPlayer, CamoType camoType) {
        for (int i = 1; i < 5; i++) {
            ItemStack equipment = entityPlayer.getEquipmentInSlot(i);
            if (equipment != null && equipment.getItem() instanceof ItemArmorCamo) {
                ItemArmorCamo armor = (ItemArmorCamo) entityPlayer.getEquipmentInSlot(i).getItem();
                if (!(armor.getCamoType() == camoType || armor.getCamoType() == CamoType.UNIVERSAL)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}