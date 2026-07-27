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

package ru.BouH_.network.packets.misc.ping;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import ru.BouH_.gameplay.client.PingManager;
import ru.BouH_.network.SimplePacket;

public final class PacketPingClient extends SimplePacket {
    public PacketPingClient() {
    }

    public PacketPingClient(String name, int ping) {
        ByteBufUtils.writeUTF8String(buf(), name);
        buf().writeInt(ping);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        String name = ByteBufUtils.readUTF8String(buf());
        int ping = buf().readInt();
        if (ping == -1) {
            PingManager.instance.getPingMap().remove(name);
        }
        if (PingManager.instance.getPingMap().containsKey(name)) {
            PingManager.instance.getPingMap().replace(name, ping);
        } else {
            PingManager.instance.getPingMap().put(name, ping);
        }
    }
}