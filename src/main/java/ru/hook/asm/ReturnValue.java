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


/**
 * Р’ Р·Р°РІРёСЃРёРјРѕСЃС‚Рё РѕС‚ СЌС‚РѕРіРѕ Р·РЅР°С‡РµРЅРёСЏ РѕРїСЂРµРґРµР»СЏРµС‚СЃСЏ, С‡С‚Рѕ РІРµСЂРЅС‘С‚ С†РµР»РµРІРѕР№ РјРµС‚РѕРґ
 * РїСЂРё РІС‹С…РѕРґРµ return РїРѕСЃР»Рµ РІС‹Р·РѕРІР° С…СѓРє-РјРµС‚РѕРґР°.
 */
public enum ReturnValue {

    /**
     * Р’РѕР·РІСЂР°С‰Р°РµС‚СЃСЏ void.
     * Р�СЃРїРѕР»СЊР·СѓРµС‚СЃСЏ С‚РѕРіРґР° Рё С‚РѕР»СЊРєРѕ С‚РѕРіРґР°, РєРѕРіРґР° С†РµР»РµРІРѕР№ РјРµС‚РѕРґ РІРѕР·РІСЂР°С‰Р°РµС‚ void.
     */
    VOID,

    /**
     * Р’РѕР·РІСЂР°С‰Р°РµС‚СЃСЏ Р·Р°СЂР°РЅРµРµ СѓСЃС‚Р°РЅРѕРІР»РµРЅРЅРѕРµ РїСЂРёРјРёС‚РёС‡РЅРѕРµ Р·РЅР°С‡РµРЅРёРµ.
     * РњРѕР¶РЅРѕ РёСЃРїРѕР»СЊР·РѕРІР°С‚СЊ С‚РѕР»СЊРєРѕ РєРѕРіРґР° С†РµР»РµРІРѕР№ РјРµС‚РѕРґ РІРѕР·РІСЂР°С‰Р°РµС‚ РїСЂРёРјРёС‚РёРІ.
     */
    PRIMITIVE_CONSTANT,

    /**
     * Р’РѕР·РІСЂР°С‰Р°РµС‚СЃСЏ null.
     * РњРѕР¶РЅРѕ РёСЃРїРѕР»СЊР·РѕРІР°С‚СЊ С‚РѕР»СЊРєРѕ РєРѕРіРґР° С†РµР»РµРІРѕР№ РјРµС‚РѕРґ РІРѕР·РІСЂР°С‰Р°РµС‚ РѕР±СЉРµРєС‚.
     */
    NULL,

    /**
     * Р’РѕР·РІСЂР°С‰Р°РµС‚СЃСЏ С‚РѕС‚ РїСЂРёРјРёС‚РёРІ РёР»Рё РѕР±СЉРµРєС‚, РєРѕС‚РѕСЂС‹Р№ РІРµСЂРЅСѓР» С…СѓРє-РјРµС‚РѕРґ.
     * РњРѕР¶РЅРѕ РёСЃРїРѕР»СЊР·РѕРІР°С‚СЊ РІРѕ РІСЃРµС… СЃР»СѓС‡Р°СЏС…, РєСЂРѕРјРµ С‚РѕРіРѕ, РєРѕРіРґР° С†РµР»РµРІРѕР№ РјРµС‚РѕРґ РІРѕР·РІСЂР°С‰Р°РµС‚ void.
     */
    HOOK_RETURN_VALUE,

    /**
     * Р’С‹Р·С‹РІР°РµС‚ РґСЂСѓРіРѕР№ РјРµС‚РѕРґ РІ С‚РѕРј Р¶Рµ РєР»Р°СЃСЃРµ Рё СЃ С‚РµРјРё Р¶Рµ РїР°СЂР°РјРµС‚СЂР°РјРё, С‡С‚Рѕ Рё С…СѓРє-РјРµС‚РѕРґ, РЅРѕ СЃ РґСЂСѓРіРёРј РЅР°Р·РІР°РЅРёРµРј.
     * Р’РѕР·РІСЂР°С‰Р°РµС‚ РїСЂРёРјРёС‚РёРІ РёР»Рё РѕР±СЉРµРєС‚, РєРѕС‚РѕСЂС‹Р№ РІРµСЂРЅСѓР» РІС‹Р·РІР°РЅРЅС‹Р№ РјРµС‚РѕРґ.
     */
    ANOTHER_METHOD_RETURN_VALUE

}
