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
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import ru.BouH_.init.BlocksZp;

public class ItemTorchSword extends ItemSword {
    public ItemTorchSword(ToolMaterial p_i45327_1_) {
        super(p_i45327_1_);
    }

    public float getStrVsBlock(ItemStack p_150893_1_, Block p_150893_2_) {
        Material material = p_150893_2_.getMaterial();
        return p_150893_2_ == Blocks.web ? 15 : p_150893_2_ == BlocksZp.scrap ? 24 : material != Material.plants && material != Material.vine && material != Material.coral && material != Material.leaves && material != Material.gourd ? 1.0F : 1.5F;
    }

    public boolean canItemHarvestBlock(Block p_150897_1_) {
        return p_150897_1_ == Blocks.web || p_150897_1_ == BlocksZp.scrap;
    }

    public boolean hitEntity(ItemStack stack, EntityLivingBase p_77644_2_, EntityLivingBase p_77644_3_) {
        p_77644_2_.setFire(3);
        return super.hitEntity(stack, p_77644_2_, p_77644_3_);
    }
}
