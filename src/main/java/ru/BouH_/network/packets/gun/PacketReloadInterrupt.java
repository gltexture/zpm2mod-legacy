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

package ru.BouH_.network.packets.gun;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import ru.BouH_.items.gun.base.AGunBase;
import ru.BouH_.network.SimplePacket;

public class PacketReloadInterrupt extends SimplePacket {
    public PacketReloadInterrupt() {
    }

    @Override
    public void server(EntityPlayerMP player) {
        ItemStack stack = player.getHeldItem();
        if (stack.getItem() instanceof AGunBase) {
            AGunBase aGunBase = ((AGunBase) stack.getItem());
            if (aGunBase.canInterruptReloading(player, stack)) {
                player.getEntityData().setBoolean("interruptReloading", true);
            }
        }
    }
}