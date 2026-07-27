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

package ru.BouH_.fun.tiles;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import ru.BouH_.network.NetworkHandler;
import ru.BouH_.network.packets.fun.PacketTacticBlockOwner;

public class TileTacticalBlock extends TileEntity {
    public String owner = "";
    protected int usages;
    private int ticks;

    public void setOwner(String text) {
        this.owner = text;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void updateEntity() {
        if (!this.worldObj.isRemote && this.ticks++ >= 20) {
            if (!this.owner.isEmpty()) {
                EntityPlayer entityPlayer = this.worldObj.getPlayerEntityByName(this.owner);
                if (entityPlayer != null) {
                    EntityPlayerMP entityPlayerMP = (EntityPlayerMP) entityPlayer;
                    NetworkHandler.NETWORK.sendTo(new PacketTacticBlockOwner(this.xCoord, this.yCoord, this.zCoord), entityPlayerMP);
                }
            }
            this.ticks = 0;
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.setInteger("usages", this.usages);
        if (!this.owner.isEmpty()) {
            nbt.setString("owner", this.owner);
        }
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.usages = nbt.getInteger("usages");
        if (nbt.hasKey("owner")) {
            this.setOwner(nbt.getString("owner"));
        }
    }
}

