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

package ru.BouH_.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import ru.BouH_.Main;
import ru.BouH_.init.ItemsZp;

import java.util.ArrayList;

public class BlockScrap extends Block {

    public BlockScrap() {
        super(Material.iron);
    }

    public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int metadata, int fortune) {
        ArrayList<ItemStack> ret = new ArrayList<>();
        if (Main.rand.nextFloat() <= 0.5f) {
            ret.add(new ItemStack(ItemsZp.armature, 1, Main.rand.nextInt(ItemsZp.armature.getMaxDurability())));
        }
        ret.add(new ItemStack(ItemsZp.scrap_material, Main.rand.nextInt(6)));
        return ret;
    }

    public boolean canHarvestBlock(EntityPlayer player, int meta) {
        return player.getHeldItem() != null && (player.getHeldItem().getItem() == ItemsZp.inferno || player.getHeldItem().getItem() == ItemsZp.crowbar || player.getHeldItem().getItem() == ItemsZp.wrench);
    }

    protected boolean canSilkHarvest() {
        return false;
    }
}