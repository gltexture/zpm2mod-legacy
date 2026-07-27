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

package ru.BouH_.network.packets.nbt;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import ru.BouH_.network.SimplePacket;

public class PacketMiscPlayerNbtInfo extends SimplePacket {

    public PacketMiscPlayerNbtInfo() {
    }

    public PacketMiscPlayerNbtInfo(int entId, NBTTagCompound nbtTagCompound) {
        buf().writeInt(entId);
        ByteBufUtils.writeTag(buf(), nbtTagCompound);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        int id = buf().readInt();
        NBTTagCompound nbtTagCompound = ByteBufUtils.readTag(buf());
        if (player.worldObj.getEntityByID(id) != null) {
            EntityPlayer pl = (EntityPlayer) player.worldObj.getEntityByID(id);
            pl.getEntityData().setInteger("acid", nbtTagCompound.getInteger("acid"));
            pl.getEntityData().setInteger("holy", nbtTagCompound.getInteger("holy"));
            pl.getEntityData().setInteger("cdReload", nbtTagCompound.getInteger("cdReload"));
            pl.getEntityData().setBoolean("isReloading", nbtTagCompound.getBoolean("isReloading"));
            pl.getEntityData().setBoolean("isUnReloading", nbtTagCompound.getBoolean("isUnReloading"));
        }
    }
}