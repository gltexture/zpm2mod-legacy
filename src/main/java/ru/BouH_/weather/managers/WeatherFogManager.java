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

package ru.BouH_.weather.managers;

import ru.BouH_.Main;

public class WeatherFogManager implements IWeatherInfo {
    private static final long serialVersionUID = 1337L;
    public final String name;
    private final int dimension;
    private boolean isStarted;
    private int timeTicks;
    private int timeUntilStart;
    private int depth;

    public WeatherFogManager(String name, int dimension) {
        this.name = name;
        this.dimension = dimension;
        this.resetTimer();
    }

    public boolean isStarted() {
        return this.isStarted;
    }

    public void setStarted(boolean started) {
        this.isStarted = started;
    }

    public void resetTimer() {
        this.timeUntilStart = 20000 + Main.rand.nextInt(40001);
    }

    public int getTimeUntilStart() {
        return this.timeUntilStart;
    }

    public void setTimeUntilStart(int timeUntilStart) {
        this.timeUntilStart = timeUntilStart;
    }

    public int getDimension() {
        return this.dimension;
    }

    public int getTimeTicks() {
        return this.timeTicks;
    }

    public void setTimeTicks(int timeTicks) {
        this.timeTicks = timeTicks;
    }

    public int getDepth() {
        return this.depth;
    }

    public void setDepth(int depth) {
        this.depth = depth;
    }
}
