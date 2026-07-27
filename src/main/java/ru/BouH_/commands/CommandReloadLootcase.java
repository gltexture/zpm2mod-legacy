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

package ru.BouH_.commands;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import ru.BouH_.tiles.TileLootCase;

public class CommandReloadLootcase extends CommandBase {

    @Override
    public String getCommandName() {
        return "reloadLoot";
    }

    @Override
    public String getCommandUsage(ICommandSender commandSender) {
        return "/reloadLoot";
    }

    @Override
    public void processCommand(ICommandSender commandSender, String[] args) {
        if (commandSender instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) commandSender;
            if (args.length > 0) {
                throw new WrongUsageException(this.getCommandUsage(commandSender));
            }
            for (Object tileEntity : player.worldObj.loadedTileEntityList) {
                TileEntity tile = (TileEntity) tileEntity;
                if (tile instanceof TileLootCase) {
                    TileLootCase tileLootCase = (TileLootCase) tile;
                    tileLootCase.reloadChest(1);
                    notifyOperators(commandSender, this, "Reloaded LootCase [" + tileLootCase.xCoord + ", " + tileLootCase.yCoord + ", " + tileLootCase.zCoord + "]");
                }
            }
        }
    }
}

