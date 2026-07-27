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

import org.objectweb.asm.MethodVisitor;

/**
 * Р¤Р°Р±СЂРёРєР°, Р·Р°РґР°СЋС‰Р°СЏ С‚РёРї РёРЅР¶РµРєС‚РѕСЂР° С…СѓРєРѕРІ. Р¤Р°РєС‚РёС‡РµСЃРєРё, РѕС‚ РІС‹Р±РѕСЂР° С„Р°Р±СЂРёРєРё Р·Р°РІРёСЃРёС‚ С‚Рѕ, РІ РєР°РєРёРµ СѓС‡Р°СЃС‚РєРё РєРѕРґР° РїРѕРїР°РґС‘С‚ С…СѓРє.
 * "Р�Р· РєРѕСЂРѕР±РєРё" РґРѕСЃС‚СѓРїРЅРѕ РґРІР° С‚РёРїР° РёРЅР¶РµРєС‚РѕСЂРѕРІ: MethodEnter, РєРѕС‚РѕСЂС‹Р№ РІСЃС‚Р°РІР»СЏРµС‚ С…СѓРє РЅР° РІС…РѕРґРµ РІ РјРµС‚РѕРґ,
 * Рё MethodExit, РєРѕС‚РѕСЂС‹Р№ РІСЃС‚Р°РІР»СЏРµС‚ С…СѓРє РЅР° РєР°Р¶РґРѕРј РІС‹С…РѕРґРµ.
 */
public abstract class HookInjectorFactory {

    /**
     * РњРµС‚РѕРґ AdviceAdapter#visitInsn() - С€С‚СѓРєР° СЃС‚СЂР°РЅРЅР°СЏ. РўР°Рј РїРѕС‡РµРјСѓ-С‚Рѕ РІС‹Р·РѕРІ СЃР»РµРґСѓСЋС‰РµРіРѕ MethodVisitor'a
     * РїСЂРѕРёР·РІРѕРґРёС‚СЃСЏ РїРѕСЃР»Рµ Р»РѕРіРёРєРё, Р° РЅРµ РґРѕ, РєР°Рє РІРѕ РІСЃРµС… РѕСЃС‚Р°Р»СЊРЅС‹С… СЃР»СѓС‡Р°СЏС…. РџРѕСЌС‚РѕРјСѓ РґР»СЏ MethodExit РїСЂРёРѕСЂРёС‚РµС‚
     * С…СѓРєРѕРІ РёРЅРІРµСЂС‚РёСЂСѓРµС‚СЃСЏ.
     */
    protected boolean isPriorityInverted = false;

    abstract HookInjectorMethodVisitor createHookInjector(MethodVisitor mv, int access, String name, String desc,
                                                          AsmHook hook, HookInjectorClassVisitor cv);


    static class MethodEnter extends HookInjectorFactory {

        public static final MethodEnter INSTANCE = new MethodEnter();

        private MethodEnter() {
        }

        @Override
        public HookInjectorMethodVisitor createHookInjector(MethodVisitor mv, int access, String name, String desc,
                                                            AsmHook hook, HookInjectorClassVisitor cv) {
            return new HookInjectorMethodVisitor.MethodEnter(mv, access, name, desc, hook, cv);
        }

    }

    static class MethodExit extends HookInjectorFactory {

        public static final MethodExit INSTANCE = new MethodExit();

        private MethodExit() {
            isPriorityInverted = true;
        }

        @Override
        public HookInjectorMethodVisitor createHookInjector(MethodVisitor mv, int access, String name, String desc,
                                                            AsmHook hook, HookInjectorClassVisitor cv) {
            return new HookInjectorMethodVisitor.MethodExit(mv, access, name, desc, hook, cv);
        }
    }

    static class LineNumber extends HookInjectorFactory {

        private final int lineNumber;

        public LineNumber(int lineNumber) {
            this.lineNumber = lineNumber;
        }

        @Override
        public HookInjectorMethodVisitor createHookInjector(MethodVisitor mv, int access, String name, String desc,
                                                            AsmHook hook, HookInjectorClassVisitor cv) {
            return new HookInjectorMethodVisitor.LineNumber(mv, access, name, desc, hook, cv, lineNumber);
        }
    }

}
