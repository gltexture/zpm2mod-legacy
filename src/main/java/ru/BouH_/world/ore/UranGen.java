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

package ru.BouH_.world.ore;

import cpw.mods.fml.common.IWorldGenerator;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import ru.BouH_.Main;
import ru.BouH_.init.BlocksZp;
import ru.BouH_.proxy.CommonProxy;

import java.util.Random;

public class UranGen implements IWorldGenerator {
    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        if (world.provider.dimensionId == 0) {
            for (int i = 0; i < 16; i++) {
                int x = chunkX * 16 + Main.rand.nextInt(16);
                int y = 1 + Main.rand.nextInt(32);
                int z = chunkZ * 16 + Main.rand.nextInt(16);
                if (world.getBiomeGenForCoords(x, z) == CommonProxy.biome_rad1 || world.getBiomeGenForCoords(x, z) == CommonProxy.biome_rad2) {
                    if (world.getBlock(x, y, z) == Blocks.stone) {
                        if (world.isAirBlock(x - 1, y, z) || world.isAirBlock(x + 1, y, z) || world.isAirBlock(x, y, z - 1) || world.isAirBlock(x, y, z + 1) || world.isAirBlock(x, y - 1, z) || world.isAirBlock(x, y + 1, z)) {
                            world.setBlock(x, y, z, BlocksZp.uranium, 0, 2);
                        }
                    }
                }
            }
        }
    }
}
