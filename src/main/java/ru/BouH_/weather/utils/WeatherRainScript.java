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

package ru.BouH_.weather.utils;

import java.io.Serializable;

public class WeatherRainScript implements Serializable {
    private final int time;
    private final boolean thundering;
    private final float rainStrength;
    private final float cloudyStrength;

    public WeatherRainScript(int time, boolean thundering, float rainStrength, float cloudyStrength) {
        this.time = time;
        this.thundering = thundering;
        this.rainStrength = rainStrength;
        this.cloudyStrength = cloudyStrength;
    }

    public boolean isThundering() {
        return this.thundering;
    }

    public int getTime() {
        return this.time;
    }

    public float getRainStrength() {
        return this.rainStrength;
    }

    public float getCloudyStrength() {
        return this.cloudyStrength;
    }
}
