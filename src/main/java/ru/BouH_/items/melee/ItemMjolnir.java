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

import cpw.mods.fml.common.network.NetworkRegistry;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import ru.BouH_.Main;
import ru.BouH_.network.NetworkHandler;
import ru.BouH_.network.packets.particles.ParticleSpark;

public class ItemMjolnir extends ItemPickaxe {
    public ItemMjolnir(ToolMaterial p_i45327_1_) {
        super(p_i45327_1_);
    }

    public boolean hitEntity(ItemStack stack, EntityLivingBase p_77644_2_, EntityLivingBase p_77644_3_) {
        p_77644_2_.addPotionEffect(new PotionEffect(2, 100));
        p_77644_2_.worldObj.playSoundAtEntity(p_77644_2_, Main.MODID + ":electro", 1.0F, 0.9f + Main.rand.nextFloat() * 0.1f);
        NetworkHandler.NETWORK.sendToAllAround(new ParticleSpark(p_77644_2_.getEntityId()), new NetworkRegistry.TargetPoint(p_77644_2_.dimension, p_77644_2_.posX, p_77644_2_.posY, p_77644_2_.posZ, 256));
        return super.hitEntity(stack, p_77644_2_, p_77644_3_);
    }
}
