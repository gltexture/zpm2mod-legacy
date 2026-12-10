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

package ru.BouH_.world;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.FMLLaunchHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.ChunkProviderGenerate;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.DimensionManager;
import ru.BouH_.ConfigZp;
import ru.BouH_.proxy.CommonProxy;

public class WorldZp extends WorldProvider {
    private WorldType worldType;

    public WorldZp() {
    }

    public void registerWorldChunkManager() {
        WorldType worldType;
        switch (ConfigZp.plagueZoneType) {
            case 0: {
                this.worldType = WorldType.FLAT;
                break;
            }
            case 1: {
                this.worldType = WorldType.DEFAULT;
                break;
            }
            case 2: {
                this.worldType = CommonProxy.worldTypeZp;
                break;
            }
          //  case 3: {
          //      this.worldType = CommonProxy.worldTypeZpPhys;
          //      break;
          //  }
            case 3: {
                this.worldType = CommonProxy.worldTypeHardCoreZp;
                break;
            }
            default: {
                this.worldType = CommonProxy.worldTypeCrazyZp;
                break;
            }
        }
        this.worldChunkMgr = new WorldChunkManager(this.getSeed(), this.worldType);
        this.dimensionId = 2;
    }

    public WorldType getWorldType() {
        return this.worldType;
    }

    public String getDimensionName() {
        return "Plague Zone";
    }

    public void setWorldTime(long time) {
        super.setWorldTime(time);
    }

    @Override
    public boolean isDaytime() {
        if (FMLLaunchHandler.side().isClient()) {
            return super.isDaytime();
        }
        return !MinecraftServer.getServer().worldServers[0].isDaytime();
    }

    public long getWorldTime() {
        if (FMLLaunchHandler.side().isClient()) {
            return super.getWorldTime();
        }
        return MinecraftServer.getServer().worldServers[0].getWorldTime() + 12000;
    }

    public IChunkProvider createChunkGenerator() {
        return new ChunkProviderZp(this.worldObj, this.getSeed(), false);
    }
}
