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

package ru.BouH_.network.packets.particles;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import ru.BouH_.network.SimplePacket;

public class ParticleItemCrack extends SimplePacket {
    public ParticleItemCrack() {
    }

    public ParticleItemCrack(int id, int itemId) {
        buf().writeInt(id);
        buf().writeInt(itemId);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        int id = buf().readInt(), itemId = buf().readInt();
        if (player.worldObj.getEntityByID(id) != null) {
            ((EntityPlayer) player.worldObj.getEntityByID(id)).renderBrokenItemStack(new ItemStack(Item.getItemById(itemId)));
        }
    }
}
