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

package ru.BouH_.weather.base;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;
import ru.BouH_.Main;
import ru.BouH_.weather.managers.WeatherFogManager;
import ru.BouH_.world.generator.save.WorldSaveEvents;

import java.io.*;

public class WorldSaveFog extends WorldSavedData {
    public WorldSaveFog(String id) {
        super(id);
    }

    public static WorldSaveFog getStorage(World world) {
        String ID = WorldSaveFog.class.getName() + "_" + world.provider.dimensionId;
        if (world.mapStorage != null) {
            WorldSaveFog data = (WorldSaveFog) world.mapStorage.loadData(WorldSaveFog.class, ID);
            if (data != null) {
                return data;
            } else {
                data = new WorldSaveFog(ID);
                data.markDirty();
                world.mapStorage.setData(ID, data);
            }
        }
        return null;
    }

    @Override
    public void readFromNBT(NBTTagCompound p_76184_1_) {
        WeatherHandler.instance.fogManagerMap.forEach((t, e) -> {
            try (ByteArrayInputStream byteArrayOutputStream = new ByteArrayInputStream(p_76184_1_.getByteArray(e.name))) {
                try (ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayOutputStream)) {
                    WeatherFogManager weatherFogManager = (WeatherFogManager) objectInputStream.readObject();
                    e.setTimeTicks(weatherFogManager.getTimeTicks());
                    e.setStarted(weatherFogManager.isStarted());
                    e.setTimeUntilStart(weatherFogManager.getTimeUntilStart());
                    e.setDepth(weatherFogManager.getDepth());
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
    }

    @Override
    public void writeToNBT(NBTTagCompound p_76187_1_) {
        WeatherHandler.instance.fogManagerMap.forEach((t, e) -> {
            try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
                try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream)) {
                    objectOutputStream.writeObject(e);
                }
                p_76187_1_.setByteArray(e.name, byteArrayOutputStream.toByteArray());
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
    }
}
