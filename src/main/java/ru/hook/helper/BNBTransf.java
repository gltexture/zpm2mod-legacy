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

package ru.hook.helper;

import com.bloodnbonesgaming.lib.core.ASMAdditionHelper;
import com.bloodnbonesgaming.lib.core.BNBGamingClassTransformer;
import com.bloodnbonesgaming.lib.core.module.IClassTransformerModule;
import com.bloodnbonesgaming.lib.core.module.ModuleASMAdditionHelper;
import com.bloodnbonesgaming.lib.core.module.ModuleItemRightClickEvent;
import com.bloodnbonesgaming.lib.core.module.ModulePerformAdditions;
import com.google.common.collect.Lists;
import squeek.asmhelper.com.bloodnbonesgaming.lib.ObfHelper;

import java.util.List;

public class BNBTransf extends BNBGamingClassTransformer {
    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null || transformedName == null) {
            return basicClass;
        }

        if (transformedName.startsWith("squeek.asmhelper.")) {
            return basicClass;
        }

        String internalName = null;

        for (IClassTransformerModule transformerModule :
                BNBGamingClassTransformer.getTransformerModules()) {

            for (String classToTransform : transformerModule.getClassesToTransform()) {

                if (classToTransform.equals("*") ||
                        classToTransform.equals(transformedName)) {

                    basicClass = transformerModule.transform(
                            name, transformedName, basicClass
                    );

                } else {
                    if (internalName == null) {
                        internalName = ObfHelper.getInternalClassName(transformedName);
                    }

                    if (classToTransform.equals(internalName)) {
                        basicClass = transformerModule.transform(
                                name, transformedName, basicClass
                        );
                    }
                }
            }
        }

        return basicClass;
    }

    public List<IClassTransformerModule> createModules() {
        return Lists.newArrayList(new IClassTransformerModule[]{new ModuleASMAdditionHelper(), new ModulePerformAdditions(), new ModuleItemRightClickEvent()});
    }

    public String getName() {
        return "bnblibct";
    }

    public void setAdditionHelper(ASMAdditionHelper helper) {
    }
}