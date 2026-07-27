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

package ru.BouH_.lwjgl_vector;

import java.io.Serializable;
import java.nio.FloatBuffer;

public abstract class VectorLWJGL implements Serializable, ReadableVectorLWJGL {
    protected VectorLWJGL() {
    }

    public final float length() {
        return (float) Math.sqrt(this.lengthSquared());
    }

    public abstract float lengthSquared();

    public abstract VectorLWJGL load(FloatBuffer var1);

    public abstract VectorLWJGL negate();

    public final VectorLWJGL normalise() {
        float len = this.length();
        if (len != 0.0F) {
            float l = 1.0F / len;
            return this.scale(l);
        } else {
            throw new IllegalStateException("Zero length vector");
        }
    }

    public abstract VectorLWJGL store(FloatBuffer var1);

    public abstract VectorLWJGL scale(float var1);
}
