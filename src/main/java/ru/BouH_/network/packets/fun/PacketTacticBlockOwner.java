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
import net.minecraft.tileentity.TileEntity;
import ru.BouH_.fun.tiles.TileTacticalBlock;
import ru.BouH_.network.SimplePacket;

public class PacketTacticBlockOwner extends SimplePacket {
    public PacketTacticBlockOwner() {
    }

    public PacketTacticBlockOwner(int x, int y, int z) {
        buf().writeInt(x).writeInt(y).writeInt(z);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        int x = buf().readInt();
        int y = buf().readInt();
        int z = buf().readInt();
        TileEntity tileEntity = player.worldObj.getTileEntity(x, y, z);
        if (tileEntity != null) {
            if (tileEntity instanceof TileTacticalBlock) {
                TileTacticalBlock tileTacticalBlock = (TileTacticalBlock) tileEntity;
                tileTacticalBlock.setOwner(player.getDisplayName());
            }
        }
    }
}
