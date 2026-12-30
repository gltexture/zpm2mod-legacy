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

package ru.BouH_.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemTool;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import ru.BouH_.Main;
import ru.BouH_.entity.zombie.AZombieBase;
import ru.BouH_.options.zm.SettingsZombieMiningZp;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ZPGlobalBlocksDestroyMemory {
    private final Map<BlockPos, BlockMemory> memory = new HashMap<>();

    // @Nullable zombie
    public boolean addProgress(World world, AZombieBase zombie, int x, int y, int z, float progressInc, float mobStrength, int memTicks) {
        if (world.isRemote) {
            return false;
        }
        Block block = world.getBlock(x, y, z);
        if (block == Blocks.air || AIMining.globalBlocksBlackList.contains(block)) {
            return false;
        }
        int hardness = getBlockHardness(world, zombie, block, x, y, z, mobStrength);
       // System.out.println(hardness);
        if (hardness < 0) {
            return false;
        }
        BlockPos pos = new BlockPos(x, y, z);
        BlockMemory blockMemory = memory.get(pos);
        if (blockMemory == null || blockMemory.block != block) {
            blockMemory = new BlockMemory(block, 0.0F, world.getTotalWorldTime(), memTicks);
            memory.put(pos, blockMemory);
        }
        blockMemory.timeStamp = world.getTotalWorldTime();
        blockMemory.progress += progressInc + (mobStrength * 0.1f);
        if (blockMemory.progress >= hardness) {
            memory.remove(pos);
            world.breakBlock(x, y, z, false);
            if (block == Blocks.trapdoor || block == Blocks.wooden_door || block == Blocks.fence_gate) {
                world.playSoundEffect(x, y, z, "mob.zombie.woodbreak", 0.5F, 0.8F + Main.rand.nextFloat() * 0.2F);
            }
            return true;
        }
        return false;
    }

    public float getProgress(int x, int y, int z) {
        BlockMemory blockMemory = memory.get(new BlockPos(x, y, z));
        return blockMemory != null ? blockMemory.progress : -1.0F;
    }

    public void resetTicks(World world, int x, int y, int z) {
        BlockMemory blockMemory = memory.get(new BlockPos(x, y, z));
        if (blockMemory != null) {
            blockMemory.timeStamp = world.getTotalWorldTime();
        }
    }

    public void refreshMemory(World world) {
        Iterator<Map.Entry<BlockPos, BlockMemory>> iterator = memory.entrySet().iterator();
        long worldTime = world.getTotalWorldTime();
        while (iterator.hasNext()) {
            Map.Entry<BlockPos, BlockMemory> entry = iterator.next();
            BlockPos pos = entry.getKey();
            BlockMemory blockMemory = entry.getValue();
            if (worldTime - blockMemory.timeStamp > blockMemory.memTicks) {
                iterator.remove();
                continue;
            }
            if (world.getBlock(pos.x, pos.y, pos.z) != blockMemory.block) {
                iterator.remove();
            }
        }
    }

    // OLD
   //private int getBlockHardness(World world, AZombieBase zombie, Block block, int x, int y, int z, float mobStrength) {
   //    if (SettingsZombieMiningZp.miningMap.containsKey(block.getUnlocalizedName())) {
   //        return SettingsZombieMiningZp.miningMap.get(block.getUnlocalizedName());
   //    }
   //    if (block == Blocks.wooden_door) {
   //        return 100;
   //    }
   //    float blockHardness = block.getBlockHardness(world, x, y, z);
   //    if (blockHardness < 0.0F) {
   //        return -1;
   //    }
   //    float hardness = Math.min(blockHardness, 500.0F);
   //    double salt = Math.sqrt(hardness * 0.4F);
   //    if (hardness >= 1.0F) {
   //        salt = Math.max(Math.sqrt(hardness * 0.2F), 1.0F);
   //    }
   //    float toolStrength = zombie == null ? 0.0f : getMobToolStrength(zombie, block);
   //    int init = world.difficultySetting == EnumDifficulty.HARD ? 180 : 220;
   //    return (int) ((init - toolStrength * 3.0F) * salt - mobStrength * 2.0F);
   //}

    private int getBlockHardness(World world, AZombieBase zombie, Block block, int x, int y, int z, float mobStrength) {
        if (SettingsZombieMiningZp.miningMap.containsKey(block.getUnlocalizedName())) {
            return SettingsZombieMiningZp.miningMap.get(block.getUnlocalizedName());
        }
        if (block == Blocks.wooden_door) {
            return 100;
        }
        float blockHardness = block.getBlockHardness(world, x, y, z);
        if (blockHardness < 0.0F) {
            return -1;
        }
        float coefficient = world.difficultySetting == EnumDifficulty.HARD ? 0.003F : 0.004F;
        return (int) (24000.0F * (1.0F - Math.exp(-coefficient * blockHardness)));
    }

    private float getMobToolStrength(AZombieBase zombie, Block block) {
        if (zombie.getHeldItem() != null) {
            Item heldItem = zombie.getHeldItem().getItem();
            if (heldItem instanceof ItemTool) {
                ItemTool itemTool = (ItemTool) heldItem;
                return itemTool.getStrVsBlock(zombie.getHeldItem(), block);
            }
        }
        return 0.0F;
    }

    private static class BlockPos {
        final int x;
        final int y;
        final int z;

        BlockPos(int x, int y, int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }

            if (!(object instanceof BlockPos)) {
                return false;
            }

            BlockPos other = (BlockPos) object;

            return x == other.x && y == other.y && z == other.z;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            result = 31 * result + z;
            return result;
        }
    }

    private static class BlockMemory {
        final Block block;
        final int memTicks;

        long timeStamp;
        float progress;

        BlockMemory(Block block, float progress, long timeStamp, int memTicks) {
            this.block = block;
            this.progress = progress;
            this.timeStamp = timeStamp;
            this.memTicks = memTicks;
        }
    }
}