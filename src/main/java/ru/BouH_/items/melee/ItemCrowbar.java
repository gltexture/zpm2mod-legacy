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

package ru.BouH_.items.melee;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.world.World;
import ru.BouH_.init.BlocksZp;

public class ItemCrowbar extends ItemSword {
    public ItemCrowbar(Item.ToolMaterial p_i45327_1_) {
        super(p_i45327_1_);
    }

    public float getStrVsBlock(ItemStack p_150893_1_, Block p_150893_2_) {
        Material material = p_150893_2_.getMaterial();
        return p_150893_2_ == BlocksZp.scrap ? 5.25f : material != Material.plants && material != Material.vine && material != Material.coral && material != Material.leaves && material != Material.gourd ? 1.0F : 1.5F;
    }

    public boolean onBlockDestroyed(ItemStack stack, World worldIn, Block blockIn, int p_150894_4_, int p_150894_5_, int p_150894_6_, EntityLivingBase p_150894_7_) {
        if (blockIn == BlocksZp.scrap) {
            stack.damageItem(5, p_150894_7_);
        } else if ((double) blockIn.getBlockHardness(worldIn, p_150894_4_, p_150894_5_, p_150894_6_) != 0.0D) {
            stack.damageItem(2, p_150894_7_);
        }
        return true;
    }

    public boolean canItemHarvestBlock(Block p_150897_1_) {
        return p_150897_1_ == Blocks.web || p_150897_1_ == BlocksZp.scrap;
    }
}
