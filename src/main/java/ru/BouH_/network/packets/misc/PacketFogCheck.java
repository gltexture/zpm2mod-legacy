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
import ru.BouH_.weather.base.WeatherFog;
import ru.BouH_.weather.base.WeatherHandler;

public class PacketFogCheck extends SimplePacket {
    public PacketFogCheck() {
    }

    public PacketFogCheck(boolean isStartedFog, boolean forceStart, float depth) {
        buf().writeBoolean(isStartedFog);
        buf().writeBoolean(forceStart);
        buf().writeFloat(depth);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        boolean isStartedFog = buf().readBoolean();
        boolean forceStart = buf().readBoolean();
        float depth = buf().readFloat();
        WeatherFog weatherFog = WeatherHandler.instance.getWeatherFog();
        if (isStartedFog) {
            if (forceStart) {
                weatherFog.setWeatherFog(depth);
            } else {
                weatherFog.startWeatherFog(depth);
            }
        } else {
            if (forceStart) {
                weatherFog.clearWeatherFog();
            } else {
                weatherFog.stopWeatherFog();
            }
        }
    }
}
