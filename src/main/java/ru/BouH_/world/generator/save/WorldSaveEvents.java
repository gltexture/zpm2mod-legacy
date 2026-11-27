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
import ru.BouH_.Main;
import ru.BouH_.gameplay.WorldManager;
import ru.BouH_.world.generator.DynamicEventsGenerator;

import java.io.*;
import java.util.ArrayList;
import java.util.Set;

// UNSAFE STUPID SHIT
public class WorldSaveEvents extends WorldSavedData {

    public WorldSaveEvents(String id) {
        super(id);
    }

    public static WorldSaveEvents getStorage(World world) {
        String ID = WorldSaveEvents.class.getName() + "_" + world.provider.dimensionId;
        if (world.mapStorage != null) {
            WorldSaveEvents data = (WorldSaveEvents) world.mapStorage.loadData(WorldSaveEvents.class, ID);
            if (data != null) {
                return data;
            } else {
                data = new WorldSaveEvents(ID);
                data.markDirty();
                world.mapStorage.setData(ID, data);
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void readFromNBT(NBTTagCompound p_76184_1_) {
        try (ByteArrayInputStream byteArrayOutputStream = new ByteArrayInputStream(p_76184_1_.getByteArray("event_gen"))) {
            try (ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayOutputStream)) {
                DynamicEventsGenerator.instance.targets = (ArrayList<DynamicEventsGenerator.Target>) objectInputStream.readObject();
            } catch (ClassNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound p_76187_1_) {
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream)) {
                objectOutputStream.writeObject(DynamicEventsGenerator.instance.targets);
            }
            p_76187_1_.setByteArray("event_gen", byteArrayOutputStream.toByteArray());
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    public static class CityInfo implements Serializable {
        private final int x;
        private final int z;

        public CityInfo(int x, int z) {
            this.x = x;
            this.z = z;
        }

        public int getX() {
            return this.x;
        }

        public int getZ() {
            return this.z;
        }
    }
}
