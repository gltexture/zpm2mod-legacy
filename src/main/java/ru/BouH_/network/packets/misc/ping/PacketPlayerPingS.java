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

import net.minecraft.entity.player.EntityPlayerMP;
import ru.BouH_.entity.ieep.PlayerMiscData;
import ru.BouH_.network.NetworkHandler;
import ru.BouH_.network.SimplePacket;

public final class PacketPlayerPingS extends SimplePacket {
    public PacketPlayerPingS() {

    }

    public PacketPlayerPingS(int ping) {
        buf().writeInt(ping);
    }

    @Override
    public void server(EntityPlayerMP player) {
        int ping = buf().readInt();
        NetworkHandler.NETWORK.sendTo(new PacketPlayerPingC(), player);
        PlayerMiscData.getPlayerData(player).setPing(Math.max(ping, 0));
    }
}