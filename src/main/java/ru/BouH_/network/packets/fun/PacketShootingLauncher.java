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

import cpw.mods.fml.common.network.NetworkRegistry;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import ru.BouH_.items.gun.base.fun.ALauncherBase;
import ru.BouH_.network.NetworkHandler;
import ru.BouH_.network.SimplePacket;

public class PacketShootingLauncher extends SimplePacket {
    public PacketShootingLauncher() {

    }

    public PacketShootingLauncher(int entId) {
        buf().writeInt(entId);
    }

    @Override
    public void server(EntityPlayerMP player) {
        int entId = buf().readInt();
        ItemStack stack = player.getHeldItem();
        if (stack != null && stack.hasTagCompound()) {
            if (stack.getItem() instanceof ALauncherBase) {
                ALauncherBase iGunBase = (ALauncherBase) stack.getItem();
                if (iGunBase.isReadyToShoot(stack, player)) {
                    NetworkHandler.NETWORK.sendToAllAround(new PacketShootingLauncherC(player.getEntityId()), new NetworkRegistry.TargetPoint(player.dimension, player.posX, player.posY, player.posZ, 256));
                    iGunBase.shoot2(player, stack, player.worldObj.getEntityByID(entId));
                }
            }
        }
    }
}
