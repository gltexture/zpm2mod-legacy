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

package ru.BouH_.options;

import ru.BouH_.Main;

public class SettingTrueFalse extends SettingObject {
    private boolean flag;

    public SettingTrueFalse(String name, Object... value) {
        super(name, value);
        this.flag = (boolean) value[0];
    }

    public boolean isFlag() {
        return this.flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    @Override
    public void performSetting(Object... objects) {
        if (objects.length == 0) {
            this.setFlag(!this.isFlag());
        } else {
            this.setFlag((boolean) objects[0]);
        }
        Main.settingsZp.saveOptions();
    }
}
