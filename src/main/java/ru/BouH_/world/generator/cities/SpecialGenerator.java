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

package ru.BouH_.world.generator.cities;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.event.world.WorldEvent;
import ru.BouH_.Main;
import ru.BouH_.proxy.CommonProxy;
import ru.BouH_.world.WorldZp;
import ru.BouH_.world.biome.ICityBiome;
import ru.BouH_.world.generator.AGenerator;
import ru.BouH_.world.generator.save.WorldSaveCity;
import ru.BouH_.world.type.IWorldWithCities;
import ru.BouH_.world.type.WorldTypeCrazyZp;

import java.util.HashSet;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

// TODO REMAKE
public class SpecialGenerator extends AGenerator {
    public static SpecialGenerator instance = new SpecialGenerator();
    private final CityGenerator cityGenerator;
    private final IndustryGenerator industryGenerator;
    private final MilitaryGenerator militaryGenerator;
    public Set<WorldSaveCity.CityInfo> cities;

    protected SpecialGenerator() {
        super(0);
        this.cities = new HashSet<>();
        this.cityGenerator = new CityGenerator(this);
        this.industryGenerator = new IndustryGenerator(this);
        this.militaryGenerator = new MilitaryGenerator(this);
    }

    @SubscribeEvent
    public void onWorldLoad(WorldEvent.Load ev) {
        WorldSaveCity.getStorage(ev.world);
    }

    @SubscribeEvent
    public void onWorldSave(WorldEvent.Save ev) {
        Objects.requireNonNull(WorldSaveCity.getStorage(ev.world)).markDirty();
    }

    public static WorldType getTerType(World world) {
        if (world.provider instanceof WorldZp) {
            WorldZp worldZp = (WorldZp) world.provider;
            return worldZp.getWorldType();
        }
        return world.getWorldInfo().getTerrainType();
    }

    // 6224601282917129618
    // -1791867724161937953
    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        if (SpecialGenerator.getTerType(world) instanceof IWorldWithCities) {
            IWorldWithCities iWorldWithCities = (IWorldWithCities) SpecialGenerator.getTerType(world);
            int x = chunkX * 16 + 8;
            int z = chunkZ * 16 + 8;
            int y = this.findY(world, x, z);

            for (int i = 0; i < 3; i++) {
                if (this.checkRegion(world, x, z)) {
                    ICityGen iCityGen = this.chooseCityGen((ICityBiome) world.getBiomeGenForCoords(x, z));
                    if (iCityGen == null) {
                        return;
                    }
                    int i1 = iCityGen.getScale(world);
                    int i2 = iCityGen.defaultMatrixSize() - i;
                    int pX = x + (i1 * (i2 - 1)) / 2;
                    int pZ = z + (i1 * (i2 - 1)) / 2;
                    if (this.isPointInsideCityRange(world, null, pX, pZ, ((i2 * i1) * 2 + (iCityGen.getScale(world) / 2 + 2)) + 1 + iWorldWithCities.getDistanceBetweenCities())) {
                        return;
                    }

                    CityCheckResult cityCheckResult = iCityGen.tryGenCity(world, x, y, z, i2);
                    if (cityCheckResult != null) {
                        this.cities.add(new WorldSaveCity.CityInfo(cityCheckResult.getCityType(), world.provider.dimensionId, pX, pZ));
                        iCityGen.genCity(random, world, cityCheckResult.getX(), cityCheckResult.getY(), cityCheckResult.getZ(), i2);
                        System.out.println(x + " " + z);
                        //System.gc();

                        for (Object e : world.playerEntities) {
                            EntityPlayer entityPlayer = (EntityPlayer) e;
                            int ix = MathHelper.floor_double(entityPlayer.posX);
                            int iz = MathHelper.floor_double(entityPlayer.posZ);
                            if (this.isPointInsideCity(cityCheckResult, ix, iz, i2 * iCityGen.getScale(world))) {
                                entityPlayer.setPosition(ix, entityPlayer.worldObj.getPrecipitationHeight(ix, iz) + 1, iz);
                            }
                        }
                        return;
                    }
                }
            }
        }
    }

    private ICityGen chooseCityGen(ICityBiome cityBiome) {
        if (cityBiome == CommonProxy.biome_city) {
            return this.cityGenerator;
        }
        if (cityBiome == CommonProxy.biome_industry) {
            return this.industryGenerator;
        }
        if (cityBiome == CommonProxy.biome_military) {
            return this.militaryGenerator;
        }
        return null;
    }

    public boolean checkRegion(World world, int x, int z) {
        return world.getBiomeGenForCoords(x, z) instanceof ICityBiome;
    }

    public boolean isPointInsideCity(CityCheckResult cityCheckResult, int pX, int pZ, int range) {
        int i1 = range / 2;
        int startX = cityCheckResult.getX() - i1;
        int startZ = cityCheckResult.getZ() - i1;
        int widthX = cityCheckResult.getX() + i1;
        int widthZ = cityCheckResult.getZ() + i1;
        return pX >= startX && pZ >= startZ && pX <= widthX && pZ <= widthZ;
    }

    public boolean isPointInsideCityRange(World world, CityType cityType, int pX, int pZ, int range) {
        for (WorldSaveCity.CityInfo cityInfo : this.cities) {
            if (cityInfo.getDim() != world.provider.dimensionId) {
                continue;
            }
            int i1 = range / 2;
            int startX = cityInfo.getX() - i1;
            int startZ = cityInfo.getZ() - i1;
            int widthX = cityInfo.getX() + i1;
            int widthZ = cityInfo.getZ() + i1;
            if ((cityType == null || cityInfo.getCityType() == cityType) && pX >= startX && pZ >= startZ && pX <= widthX && pZ <= widthZ) {
                return true;
            }
        }
        return false;
    }

    public WorldSaveCity.CityInfo getCityInfo(World world, CityType cityType, int pX, int pZ, int range) {
        int halfRange = range / 2;
        for (WorldSaveCity.CityInfo cityInfo : cities) {
            if (cityInfo.getDim() != world.provider.dimensionId) {
                continue;
            }
            if (cityInfo.getCityType() != cityType) {
                continue;
            }
            int startX = cityInfo.getX() - halfRange;
            int startZ = cityInfo.getZ() - halfRange;
            int endX = cityInfo.getX() + halfRange;
            int endZ = cityInfo.getZ() + halfRange;
            if (pX >= startX && pX <= endX && pZ >= startZ && pZ <= endZ) {
                return cityInfo;
            }
        }
        return null;
    }

    private int findY(World world, int x, int z) {
        return world.getPrecipitationHeight(x, z) - 1;
    }

    @Override
    public void loadStructures() {
        this.cityGenerator.loadStructures();
        this.industryGenerator.loadStructures();
        this.militaryGenerator.loadStructures();
    }
}
