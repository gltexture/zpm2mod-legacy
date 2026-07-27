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
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraft.world.gen.feature.WorldGenerator;
import ru.BouH_.Main;
import ru.BouH_.init.BlocksZp;

import java.util.Random;

public class CopperGen implements IWorldGenerator {
    private final WorldGenerator copperGen;

    public CopperGen() {
        this.copperGen = new WorldGenMinable(BlocksZp.copper_ore, 6);
    }

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        if (world.provider.dimensionId == 0) {
            if (Main.rand.nextFloat() <= 0.465f) {
                int i1 = chunkX + random.nextInt(16);
                int j1 = random.nextInt(33) + 32;
                int k1 = chunkZ + random.nextInt(16);
                this.copperGen.generate(world, random, i1, j1, k1);
            }
        }
    }
}
