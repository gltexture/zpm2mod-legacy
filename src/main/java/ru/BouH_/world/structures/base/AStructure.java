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

package ru.BouH_.world.structures.base;

import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public abstract class AStructure {
    public final BiomeGenBase[] biomes;
    private final int chance;
    private final StructureHolder structureHolder;

    protected AStructure(StructureHolder structureHolder, int chance, BiomeGenBase... biomes) {
        this.structureHolder = structureHolder;
        this.chance = chance;
        this.biomes = biomes;
    }

    public abstract boolean runGenerator(World world, int x, int y, int z, int rotation);

    public StructureHolder getStructureHolder() {
        return this.structureHolder;
    }

    public Set<BiomeGenBase> allowedBiomes() {
        return new HashSet<>(Arrays.asList(this.biomes));
    }

    public int getChance() {
        return this.chance;
    }
}
