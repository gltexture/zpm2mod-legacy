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

package ru.BouH_.world.structures.building;

import net.minecraft.block.Block;
import net.minecraft.world.World;
import ru.BouH_.world.structures.base.AStructure;
import ru.BouH_.world.structures.base.StructureHolder;

public class EventStructure extends AStructure {

    public EventStructure(StructureHolder structureHolder, int chance) {
        super(structureHolder, chance);
    }

    @Override
    public boolean runGenerator(World world, int x, int y, int z, int rotation) {
        int dMaxX = this.getStructureHolder().getMaxX();
        int dMaxZ = this.getStructureHolder().getMaxZ();
        y -= this.getStructureHolder().getDeltaY();

        for (int i = x; i <= x + dMaxX; i++) {
            for (int j = z; j <= z + dMaxZ; j++) {
                int minY = y - 1;
                for (int k = y + 1; k <= y + this.getStructureHolder().getMaxY(); k++) {
                    world.setBlockToAir(i, k, j);
                }
            }
        }

        for (StructureHolder.BlockState blockState : this.getStructureHolder().getBlockStates()) {
            this.translateToWorld(world, x, y, z, blockState);
        }

        for (StructureHolder.BlockState blockState : this.getStructureHolder().getDecorativeBlockStates()) {
            this.translateToWorld(world, x, y, z, blockState);
        }

        return true;
    }

    private void translateToWorld(World world, int x, int y, int z, StructureHolder.BlockState blockState) {
        Block block = Block.getBlockFromName(blockState.getId());
        int posX = x + blockState.getX();
        int posZ = z + blockState.getZ();
        int posY = blockState.getY() + y;
        int meta = blockState.getMeta();

        world.setBlock(posX, posY, posZ, block, meta, 2);
        world.setBlockMetadataWithNotify(posX, posY, posZ, meta, 2);
    }
}
