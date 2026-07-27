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

package ru.BouH_.recipe_master.data;

import ru.BouH_.recipe_master.data.container.ARecipeContainer;

import java.util.ArrayList;
import java.util.List;

public class RecipeInfo {
    private final List<ARecipeContainer> aRecipeContainerList = new ArrayList<>();

    public RecipeInfo(ARecipeContainer aRecipeContainer) {
        this.aRecipeContainerList.add(aRecipeContainer);
    }

    public List<ARecipeContainer> getiRecipeContainerList() {
        return this.aRecipeContainerList;
    }

    public int getPages() {
        return this.getiRecipeContainerList().size();
    }
}
