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
import net.minecraft.entity.player.EntityPlayer;
import ru.BouH_.network.SimplePacket;
import ru.BouH_.weather.base.WeatherHandler;
import ru.BouH_.weather.base.WeatherRain;

public class PacketRainCheck extends SimplePacket {
    public PacketRainCheck() {
    }

    public PacketRainCheck(boolean isStartedRain, boolean forceStart, float rainStrength, float cloudStrength) {
        buf().writeBoolean(isStartedRain);
        buf().writeBoolean(forceStart);
        buf().writeFloat(rainStrength);
        buf().writeFloat(cloudStrength);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        boolean isStarted = buf().readBoolean();
        boolean forceStart = buf().readBoolean();
        float rainStrength = buf().readFloat();
        float cloudStrength = buf().readFloat();
        WeatherRain weatherRain = WeatherHandler.instance.getWeatherRain();
        if (isStarted) {
            if (forceStart) {
                weatherRain.setWeatherRain(rainStrength, cloudStrength);
            } else {
                weatherRain.startWeatherRain(rainStrength, cloudStrength);
            }
        } else {
            if (forceStart) {
                weatherRain.clearWeatherRain();
            } else {
                weatherRain.stopWeatherRain();
            }
        }
    }
}
