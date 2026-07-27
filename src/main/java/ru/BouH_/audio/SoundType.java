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

package ru.BouH_.audio;

import ru.BouH_.audio.data.SoundSource;

public enum SoundType {
    AMBIENT(new SoundSource(false, true)),
    BACKGROUND_MUSIC(new SoundSource(false, true)),
    BACKGROUND_EVENT(new SoundSource(false, false)),
    RELATIVE(new SoundSource(true, false)),
    RELATIVE_LOOP(new SoundSource(true, true)),
    EVENT(new SoundSource(false, false));

    private final SoundSource soundSource;

    SoundType(SoundSource soundSource) {
        this.soundSource = soundSource;
    }

    public SoundSource getSoundSource() {
        return this.soundSource;
    }
}
