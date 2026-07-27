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

package ru.BouH_.network.packets.misc;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import ru.BouH_.gameplay.client.PainUpdater;
import ru.BouH_.network.SimplePacket;

public class PacketPain extends SimplePacket {
    public PacketPain() {
    }

    public PacketPain(float str, boolean shouldStopUsing) {
        buf().writeFloat(str);
        buf().writeBoolean(shouldStopUsing);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        PainUpdater.instance.addPainUpdater(buf().readFloat());
        EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
        if (buf().readBoolean()) {
            if (entityPlayerSP.getHeldItem() != null) {
                if (entityPlayerSP.isUsingItem()) {
                    if (entityPlayerSP.getHeldItem().getItem() instanceof ItemFood) {
                        entityPlayerSP.stopUsingItem();
                        entityPlayerSP.getEntityData().setInteger("itemUsed", 20);
                    }
                }
            }
        }
    }
}
