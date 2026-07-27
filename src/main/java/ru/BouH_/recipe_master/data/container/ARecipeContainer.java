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

package ru.BouH_.recipe_master.data.container;

import net.minecraft.item.ItemStack;
import ru.BouH_.recipe_master.data.RecipeType;

import java.util.ArrayList;

public abstract class ARecipeContainer {
    private final ArrayList<ItemStack> arrayList;
    private final int stackSize;

    public ARecipeContainer(ArrayList<ItemStack> arrayList, int stackSize) {
        this.arrayList = arrayList;
        this.stackSize = stackSize;
    }

    public int getStackSize() {
        return this.stackSize;
    }

    public abstract RecipeType getType();

    public ArrayList<ItemStack> getArrayList() {
        return this.arrayList;
    }
}
