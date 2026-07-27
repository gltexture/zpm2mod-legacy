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

package ru.hook.asm;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;

import java.io.InputStream;

public class ReadClassHelper {

    public static InputStream getClassData(String className) {
        String classResourceName = '/' + className.replace('.', '/') + ".class";
        return ReadClassHelper.class.getResourceAsStream(classResourceName);
    }

    public static void acceptVisitor(InputStream classData, ClassVisitor visitor) {
        try {
            ClassReader reader = new ClassReader(classData);
            reader.accept(visitor, 0);
            classData.close();
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public static void acceptVisitor(String className, ClassVisitor visitor) {
        acceptVisitor(getClassData(className), visitor);
    }
}
