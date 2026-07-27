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
 * В зависимости от этого значения после вызова хук-метода может быть вызван return.
 */

public enum ReturnCondition {

    /**
     * return не вызывается никогда.
     */
    NEVER(false),

    /**
     * return вызывается всегда.
     */
    ALWAYS(false),

    /**
     * return вызывается, если хук-метод вернул true.
     * Нельзя применить, если хук-метод не возвращает тип boolean.
     */
    ON_TRUE(true),

    /**
     * return вызывается, если хук-метод вернул null.
     * Нельзя применить, если хук-метод возвращает void или примитив.
     */
    ON_NULL(true),

    /**
     * return вызывается, если хук-метод вернул не null.
     * Нельзя применить, если хук-метод возвращает void или примитив.
     */
    ON_NOT_NULL(true);

    public final boolean requiresCondition;

    ReturnCondition(boolean requiresCondition) {
        this.requiresCondition = requiresCondition;
    }

}
