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

package ru.BouH_.items.medicine;

import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import ru.BouH_.zpm_recipes.PoisonousFoodRecipe;

public abstract class MedicineZp extends ItemFood {
    public MedicineZp(int p_i45339_1_, float p_i45339_2_, boolean p_i45339_3_, boolean createPoisonRecipe) {
        super(p_i45339_1_, p_i45339_2_, p_i45339_3_);
        if (createPoisonRecipe) {
            PoisonousFoodRecipe.addPoisonRecipe(CraftingManager.getInstance(), new ItemStack(this));
        }
    }
}
