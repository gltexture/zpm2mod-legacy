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

import org.lwjgl.util.vector.ReadableVector3f;

import java.io.Serializable;
import java.nio.FloatBuffer;

public class Vector3fLWJGL extends VectorLWJGL implements Serializable {

    private static final long serialVersionUID = 1L;

    public float x, y, z;

    public Vector3fLWJGL() {
        super();
    }

    public Vector3fLWJGL(ReadableVector3f src) {
        set(src);
    }

    public Vector3fLWJGL(float x, float y, float z) {
        set(x, y, z);
    }

    public static Vector3fLWJGL add(Vector3fLWJGL left, Vector3fLWJGL right, Vector3fLWJGL dest) {
        if (dest == null)
            return new Vector3fLWJGL(left.x + right.x, left.y + right.y, left.z + right.z);
        else {
            dest.set(left.x + right.x, left.y + right.y, left.z + right.z);
            return dest;
        }
    }

    public static Vector3fLWJGL sub(Vector3fLWJGL left, Vector3fLWJGL right, Vector3fLWJGL dest) {
        if (dest == null)
            return new Vector3fLWJGL(left.x - right.x, left.y - right.y, left.z - right.z);
        else {
            dest.set(left.x - right.x, left.y - right.y, left.z - right.z);
            return dest;
        }
    }

    public static Vector3fLWJGL cross(
            Vector3fLWJGL left,
            Vector3fLWJGL right,
            Vector3fLWJGL dest) {

        if (dest == null)
            dest = new Vector3fLWJGL();

        dest.set(
                left.y * right.z - left.z * right.y,
                right.x * left.z - right.z * left.x,
                left.x * right.y - left.y * right.x
        );

        return dest;
    }

    public static float dot(Vector3fLWJGL left, Vector3fLWJGL right) {
        return left.x * right.x + left.y * right.y + left.z * right.z;
    }

    public static float angle(Vector3fLWJGL a, Vector3fLWJGL b) {
        float dls = dot(a, b) / (a.length() * b.length());
        if (dls < -1f)
            dls = -1f;
        else if (dls > 1.0f)
            dls = 1.0f;
        return (float) Math.acos(dls);
    }

    public void set(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void set(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector3fLWJGL set(ReadableVector3f src) {
        x = src.getX();
        y = src.getY();
        z = src.getZ();
        return this;
    }

    public float lengthSquared() {
        return x * x + y * y + z * z;
    }

    public Vector3fLWJGL translate(float x, float y, float z) {
        this.x += x;
        this.y += y;
        this.z += z;
        return this;
    }

    public VectorLWJGL negate() {
        x = -x;
        y = -y;
        z = -z;
        return this;
    }

    public Vector3fLWJGL negate(Vector3fLWJGL dest) {
        if (dest == null)
            dest = new Vector3fLWJGL();
        dest.x = -x;
        dest.y = -y;
        dest.z = -z;
        return dest;
    }

    public Vector3fLWJGL normalise(Vector3fLWJGL dest) {
        float l = length();

        if (dest == null)
            dest = new Vector3fLWJGL(x / l, y / l, z / l);
        else
            dest.set(x / l, y / l, z / l);

        return dest;
    }

    public VectorLWJGL load(FloatBuffer buf) {
        x = buf.get();
        y = buf.get();
        z = buf.get();
        return this;
    }

    public VectorLWJGL scale(float scale) {

        x *= scale;
        y *= scale;
        z *= scale;

        return this;

    }

    public VectorLWJGL store(FloatBuffer buf) {

        buf.put(x);
        buf.put(y);
        buf.put(z);

        return this;
    }

    public String toString() {

        String sb = "Vector3f[" +
                x +
                ", " +
                y +
                ", " +
                z +
                ']';
        return sb;
    }

    public final float getX() {
        return x;
    }

    public final void setX(float x) {
        this.x = x;
    }

    public final float getY() {
        return y;
    }

    public final void setY(float y) {
        this.y = y;
    }

    public float getZ() {
        return z;
    }

    public void setZ(float z) {
        this.z = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Vector3fLWJGL other = (Vector3fLWJGL) obj;
        return x == other.x && y == other.y && z == other.z;
    }
}
