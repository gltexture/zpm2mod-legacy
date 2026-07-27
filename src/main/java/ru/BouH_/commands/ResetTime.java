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
import ru.BouH_.gameplay.WorldManager;

import java.util.Objects;

public class ResetTime extends CommandBase {

    @Override
    public String getCommandName() {
        return "resetTime";
    }

    @Override
    public String getCommandUsage(ICommandSender commandSender) {
        return "/resetTime";
    }

    @Override
    public void processCommand(ICommandSender commandSender, String[] args) {
        commandSender.getEntityWorld().setWorldTime(0);
        WorldManager.WorldSaveDay saveDay = WorldManager.WorldSaveDay.getStorage(commandSender.getEntityWorld());
        if (saveDay != null) {
            saveDay.day = 0;
        }
    }
}

