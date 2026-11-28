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

package com.bloodnbonesgaming.blockphysics.hlp;

import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import squeek.asmhelper.com.bloodnbonesgaming.lib.ASMHelper;

public final class BPASMHelper {

    private BPASMHelper() {}

    public static MethodNode findMethodNodeOfClass(ClassNode classNode, String methodName, String methodDesc) {
        MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);

        if (method != null) {
            return method;
        }

        String alternativeName = SrgMappings.getAlternativeMethodName(classNode.name, methodName, methodDesc);

        if (alternativeName == null || alternativeName.equals(methodName)) {
            return null;
        }

        return ASMHelper.findMethodNodeOfClass(classNode, alternativeName, methodDesc);
    }
}