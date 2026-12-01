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
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.world.World;
import ru.BouH_.blocks.lootCases.EnumLootGroups;
import ru.BouH_.init.ItemsZp;
import ru.BouH_.tiles.loot_spawn.LootSpawnManager;
import ru.BouH_.world.structures.base.AStructure;
import ru.BouH_.world.structures.base.StructureHolder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HeliEventStructure extends AStructure {

    public HeliEventStructure(StructureHolder structureHolder, int chance) {
        super(structureHolder, chance);
    }

    @Override
    public boolean runGenerator(World world, int x, int y, int z, int rotation) {
        int dMaxX = this.getStructureHolder().getMaxX();
        int dMaxZ = this.getStructureHolder().getMaxZ();
        y -= this.getStructureHolder().getDeltaY();

        for (int i = x; i <= x + dMaxX; i++) {
            for (int j = z; j <= z + dMaxZ; j++) {
                for (int k = y + 1; k <= y + this.getStructureHolder().getMaxY(); k++) {
                    world.setBlock(i, k, j, Blocks.air, 0, 2);
                }
            }
        }

        for (StructureHolder.BlockState blockState : this.getStructureHolder().getBlockStates()) {
            this.translateToWorld(world, x, y, z, blockState);
        }

        for (StructureHolder.BlockState blockState : this.getStructureHolder().getDecorativeBlockStates()) {
            if ((blockState.getId().equals("minecraft:grass") && blockState.getY() == 0)) {
                continue;
            }
            this.translateToWorld(world, x, y, z, blockState);
        }

        if (!world.isRemote) {
            for (int i = x; i <= x + dMaxX; i++) {
                for (int j = z; j <= z + dMaxZ; j++) {
                    for (int k = y + 1; k <= y + this.getStructureHolder().getMaxY(); k++) {
                        TileEntity tileEntity = world.getTileEntity(i, k, j);
                        if (!(tileEntity instanceof TileEntityChest)) {
                            continue;
                        }
                        TileEntityChest chest = (TileEntityChest) tileEntity;
                        List<Integer> slots = new ArrayList<>();
                        for (int slot = 0; slot < chest.getSizeInventory(); slot++) {
                            if (chest.getStackInSlot(slot) == null) {
                                slots.add(slot);
                            }
                        }
                        Collections.shuffle(slots, world.rand);
                        int lootCount = 2 + world.rand.nextInt(3);
                        int slotIndex = 0;
                        for (int loot = 0; loot < lootCount && slotIndex < slots.size(); loot++) {
                            List<LootSpawnManager> lootPool;
                            switch (world.rand.nextInt(3)) {
                                case 0:
                                    lootPool = new ArrayList<>(EnumLootGroups.Tier1Military.getLSP());
                                    break;
                                case 1:
                                    lootPool = new ArrayList<>(EnumLootGroups.Tier2Military.getLSP());
                                    break;
                                default:
                                    lootPool = new ArrayList<>(EnumLootGroups.Tier2Ammo.getLSP());
                                    break;
                            }
                            if (lootPool.isEmpty()) {
                                continue;
                            }
                            ItemStack stack = lootPool.get(world.rand.nextInt(lootPool.size())).getRandomItemStack();
                            if (stack != null) {
                                chest.setInventorySlotContents(slots.get(slotIndex++), stack);
                            }
                        }
                        if (world.rand.nextFloat() < 0.33F && slotIndex < slots.size()) {
                            Item[] uniqueItems = {
                                    ItemsZp.ak101,
                                    ItemsZp.m14ebr,
                                    ItemsZp.barrett_m82a1,
                                    ItemsZp.m79,
                                    ItemsZp.rpg28,
                                    ItemsZp.javelin,
                                    ItemsZp.bio_weapon
                            };
                            int[] weights = {
                                    25, // AK-101
                                    25, // M14 EBR
                                    19,  // Barrett
                                    14,  // M79
                                    10,  // RPG-28
                                    5,   // Javelin
                                    2   // BIO
                            };
                            int totalWeight = 0;
                            for (int weight : weights) {
                                totalWeight += weight;
                            }
                            int randomWeight = world.rand.nextInt(totalWeight);
                            Item item = null;
                            for (int i1 = 0; i1 < weights.length; i1++) {
                                randomWeight -= weights[i1];
                                if (randomWeight < 0) {
                                    item = uniqueItems[i1];
                                    break;
                                }
                            }
                            ItemStack stack = new ItemStack(item);
                            if (stack.getMaxDurability() > 0) {
                                int durability = 30 + world.rand.nextInt(71);
                                int damage = stack.getMaxDurability() * (100 - durability) / 100;
                                stack.setMetadata(damage);
                            }
                            chest.setInventorySlotContents(slots.get(slotIndex), stack);
                        }
                        chest.markDirty();
                    }
                }
            }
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
        //world.setBlockMetadataWithNotify(posX, posY, posZ, meta, 2);
    }
}
