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

package ru.BouH_.world.generator.save;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.BouH_.world.generator.cities.CityType;
import ru.BouH_.world.generator.cities.SpecialGenerator;

import java.io.*;
import java.util.HashSet;

// UNSAFE SHIT
public class WorldSaveCity extends WorldSavedData {
    private static final Logger log = LogManager.getLogger(WorldSaveCity.class);

    public WorldSaveCity(String id) {
        super(id);
    }

    public static WorldSaveCity getStorage(World world) {
        String ID = WorldSaveCity.class.getName() + "_" + world.provider.dimensionId;
        if (world.mapStorage != null) {
            WorldSaveCity data = (WorldSaveCity) world.mapStorage.loadData(WorldSaveCity.class, ID);
            if (data != null) {
                return data;
            } else {
                data = new WorldSaveCity(ID);
                data.markDirty();
                world.mapStorage.setData(ID, data);
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void readFromNBT(NBTTagCompound p_76184_1_) {
        try (ByteArrayInputStream byteArrayOutputStream = new ByteArrayInputStream(p_76184_1_.getByteArray("city_gen"))) {
            try (ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayOutputStream)) {
                SpecialGenerator.instance.cities = (HashSet<CityInfo>) objectInputStream.readObject();
            } catch (ClassNotFoundException ex) {
                log.error("e: ", ex);
            }
        } catch (IOException ex) {
            log.error("e: ", ex);
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound p_76187_1_) {
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream)) {
                objectOutputStream.writeObject(SpecialGenerator.instance.cities);
            }
            p_76187_1_.setByteArray("city_gen", byteArrayOutputStream.toByteArray());
        } catch (IOException ex) {
            log.error("e: ", ex);
        }
    }

    public static class CityInfo implements Serializable {
        private final int dim;

        private final int x;
        private final int z;
        private final CityType cityType;
        private long lastMilitaryStrikeCd;

        public CityInfo(CityType cityType, int dim, int x, int z) {
            this.cityType = cityType;
            this.dim = dim;
            this.x = x;
            this.z = z;
            this.lastMilitaryStrikeCd = 0;
        }

        public long getLastMilitaryStrikeCd() {
            return this.lastMilitaryStrikeCd;
        }

        public CityInfo setLastMilitaryStrikeCd(long lastMilitaryStrikeCd) {
            this.lastMilitaryStrikeCd = lastMilitaryStrikeCd;
            return this;
        }

        public CityType getCityType() {
            return this.cityType;
        }

        public int getDim() {
            return this.dim;
        }

        public int getX() {
            return this.x;
        }

        public int getZ() {
            return this.z;
        }
    }
}
