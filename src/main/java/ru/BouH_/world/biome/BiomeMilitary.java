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

package ru.BouH_.world.biome;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.feature.WorldGenDeadBush;
import ru.BouH_.Main;
import ru.BouH_.init.BlocksZp;

import java.awt.*;

public class BiomeMilitary extends BiomeGenBase implements ICityBiome {
    public BiomeMilitary(int p_i45383_1_) {
        super(p_i45383_1_);
        this.topBlock = BlocksZp.frozen_dirt;
        this.fillerBlock = BlocksZp.frozen_dirt;
        this.theBiomeDecorator.treesPerChunk = -999;
        this.theBiomeDecorator.reedsPerChunk = 0;
        this.temperature = 0.5f;
        this.minHeight = -0.05f;
        this.maxHeight = -0.1f;
        this.theBiomeDecorator.grassPerChunk = 0;
        this.theBiomeDecorator.flowersPerChunk = 0;
        this.theBiomeDecorator.generateLakes = false;
    }

    public BiomeDecorator createBiomeDecorator() {
        return getModdedBiomeDecorator(new Decorator());
    }

    @SideOnly(Side.CLIENT)
    public int getSkyColorByTemp(float p_76731_1_)
    {
        p_76731_1_ /= 3.0F;

        if (p_76731_1_ < -1.0F)
        {
            p_76731_1_ = -1.0F;
        }

        if (p_76731_1_ > 1.0F)
        {
            p_76731_1_ = 1.0F;
        }

        return Color.getHSBColor(0.1F - p_76731_1_ * 0.05F, 0.1F + p_76731_1_ * 0.1F, 0.9F).getRGB();
    }

    @SideOnly(Side.CLIENT)
    public int getBiomeGrassColor(int p_150558_1_, int p_150558_2_, int p_150558_3_) {
        return 0xbcb188;
    }

    @SideOnly(Side.CLIENT)
    public int getBiomeFoliageColor(int p_150571_1_, int p_150571_2_, int p_150571_3_) {
        return 0xbcb188;
    }

    public static class Decorator extends BiomeDecorator {
        @Override
        protected void genDecorations(BiomeGenBase gen) {
            super.genDecorations(gen);
            if (this.randomGenerator.nextFloat() <= 0.2f) {
                int k = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
                int l = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
                int i1 = this.currentWorld.getPrecipitationHeight(k, l);
                if (this.currentWorld.getBlock(k, i1 - 1, l) == BlocksZp.frozen_dirt) {
                    for (int i = 0; i < 4 + Main.rand.nextInt(3); i++) {
                        if (this.currentWorld.isAirBlock(k, i1 + i, l)) {
                            this.currentWorld.setBlock(k, i1 + i, l, Blocks.log, 0, 2);
                        }
                    }
                }
            }

            for (int j = 0; j < 16; ++j) {
                int k = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
                int l = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
                int i1 = this.getInt(this.currentWorld.getHeightValue(k, l) * 2);
                WorldGenDeadBush worldGenDoublePlant = new WorldGenDeadBush(Main.rand.nextFloat() <= 0.75f ? Blocks.deadbush : Blocks.tallgrass);
                worldGenDoublePlant.generate(this.currentWorld, this.randomGenerator, k, i1, l);
            }

            for (int j = 0; j < 8; ++j) {
                int k = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
                int l = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
                int i1 = this.getInt(this.currentWorld.getHeightValue(k, l) * 2);
                WorldGenDeadBush worldGenDoublePlant = new WorldGenDeadBush((Main.rand.nextBoolean() ? BlocksZp.sand_layer : BlocksZp.gravel_layer));
                worldGenDoublePlant.generate(this.currentWorld, this.randomGenerator, k, i1, l);
            }
        }

        private int getInt(int i) {
            if (i <= 1) {
                return 0;
            }
            return Main.rand.nextInt(i);
        }
    }
}
