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
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import ru.BouH_.weather.base.WeatherHandler;
import ru.BouH_.weather.managers.WeatherFogManager;
import ru.BouH_.weather.managers.WeatherRainManager;

import java.util.List;

public class CommandWth extends CommandBase {
    public static CommandWth instance = new CommandWth();

    @Override
    public String getCommandName() {
        return "wth";
    }

    @Override
    public String getCommandUsage(ICommandSender commandSender) {
        return "/wth rain/fog/clear";
    }

    @Override
    public void processCommand(ICommandSender commandSender, String[] args) {
        if (commandSender instanceof EntityPlayer) {
            if (args.length >= 1) {
                WorldServer worldserver = MinecraftServer.getServer().worldServers[0];
                if ("clear".equalsIgnoreCase(args[0])) {
                    WeatherHandler.instance.getWeatherFog().stopWeatherFogPacket((WeatherFogManager) WeatherHandler.instance.getWorldFogInfo(((EntityPlayer) commandSender).dimension));
                    WeatherHandler.instance.getWeatherRain().stopWeatherRainPacket((WeatherRainManager) WeatherHandler.instance.getWorldRainInfo(((EntityPlayer) commandSender).dimension));
                    CommandBase.notifyOperators(commandSender, this, "commands.weather.clear");
                } else if ("fog".equalsIgnoreCase(args[0])) {
                    WeatherHandler.instance.getWeatherFog().startWeatherFogPacket((WeatherFogManager) WeatherHandler.instance.getWorldFogInfo(worldserver.getWorldInfo().getDimension()));
                    CommandBase.notifyOperators(commandSender, this, "Started Fog!");
                } else if ("rain".equalsIgnoreCase(args[0])) {
                    WeatherHandler.instance.getWeatherRain().startWeatherRainPacket((WeatherRainManager) WeatherHandler.instance.getWorldRainInfo(worldserver.getWorldInfo().getDimension()));
                    CommandBase.notifyOperators(commandSender, this, "commands.weather.rain");
                } else {
                    throw new WrongUsageException("commands.weather.usage");
                }
            } else {
                throw new WrongUsageException("commands.weather.usage");
            }
        }
    }

    public List addTabCompletionOptions(ICommandSender sender, String[] args) {
        return args.length == 1 ? CommandBase.getListOfStringsMatchingLastWord(args, "clear", "rain", "fog") : null;
    }
}

