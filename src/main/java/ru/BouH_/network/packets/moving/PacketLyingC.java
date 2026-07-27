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

package ru.BouH_.network.packets.moving;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import ru.BouH_.entity.ieep.PlayerMiscData;
import ru.BouH_.network.SimplePacket;

public class PacketLyingC extends SimplePacket {
    public PacketLyingC() {
    }

    public PacketLyingC(int plId, boolean isLying) {
        buf().writeInt(plId);
        buf().writeBoolean(isLying);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        int plId = buf().readInt();
        boolean isLying = buf().readBoolean();
        if (player.worldObj.getEntityByID(plId) != null) {
            EntityPlayer entityPlayer = (EntityPlayer) player.worldObj.getEntityByID(plId);
            if (entityPlayer != player) {
                PlayerMiscData.getPlayerData(entityPlayer).setLying(isLying);
            }
        }
    }
}
