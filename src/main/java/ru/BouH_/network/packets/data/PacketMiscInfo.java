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

package ru.BouH_.network.packets.data;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import ru.BouH_.entity.ieep.PlayerMiscData;
import ru.BouH_.network.SimplePacket;

public class PacketMiscInfo extends SimplePacket {

    public PacketMiscInfo() {
    }

    public PacketMiscInfo(int playersKilled, int zombiesKilled, int playerDeaths) {
        buf().writeInt(playersKilled);
        buf().writeInt(zombiesKilled);
        buf().writeInt(playerDeaths);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        PlayerMiscData.getPlayerData(player).setPlayersKilled(buf().readInt());
        PlayerMiscData.getPlayerData(player).setZombiesKilled(buf().readInt());
        PlayerMiscData.getPlayerData(player).setPlayerDeaths(buf().readInt());
    }
}