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

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.gen.feature.WorldGenTrees;
import ru.BouH_.hook.server.queue.WorldBlockQueue;

import java.util.Random;

public interface ICityGen {
    CityCheckResult tryGenCity(World world, int x, int y, int z);

    void genCity(Random random, World world, int x, int y, int z);

    int getScale(World world);

    int defaultMatrixSize();

    void setMatrixSize(int size);

    int getMatrixSize(World world);

    default void movePlayersAboveStructure(World world, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
        AxisAlignedBB structureBox = AxisAlignedBB.getBoundingBox(minX, minY, minZ, maxX + 1, maxY + 1, maxZ + 1);
        for (Object object : world.playerEntities) {
            EntityPlayer player = (EntityPlayer) object;
            if (!player.boundingBox.intersectsWith(structureBox)) {
                continue;
            }
            for (int offset = 1; offset <= 256; offset++) {
                AxisAlignedBB movedBox = player.boundingBox.offset(0, offset, 0);
                if (world.getCollidingBoundingBoxes(player, movedBox).isEmpty()) {
                    player.setPosition(player.posX, player.posY + offset, player.posZ);
                    break;
                }
            }
        }
    }
}
