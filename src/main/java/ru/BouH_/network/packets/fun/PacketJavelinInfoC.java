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

package ru.BouH_.network.packets.fun;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import ru.BouH_.fun.rockets.EntityJavelinRocket;
import ru.BouH_.network.SimplePacket;

public class PacketJavelinInfoC extends SimplePacket {
    public PacketJavelinInfoC() {
    }

    public PacketJavelinInfoC(int id, int entId) {
        buf().writeInt(id);
        buf().writeInt(entId);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        int id = buf().readInt();
        int entId = buf().readInt();
        if (player.worldObj.getEntityByID(id) != null) {
            EntityJavelinRocket entityJavelinRocket = (EntityJavelinRocket) player.worldObj.getEntityByID(id);
            entityJavelinRocket.setInfo(player.worldObj.getEntityByID(entId));
        }
    }
}
