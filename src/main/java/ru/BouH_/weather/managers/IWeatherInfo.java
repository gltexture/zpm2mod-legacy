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

import java.io.Serializable;

public interface IWeatherInfo extends Serializable {
    boolean isStarted();

    void setStarted(boolean started);

    int getDimension();

    int getTimeTicks();

    void setTimeTicks(int timeTicks);

    int getTimeUntilStart();

    void setTimeUntilStart(int timeUntilStart);

    void resetTimer();
}
