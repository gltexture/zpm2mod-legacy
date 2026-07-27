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

package ru.BouH_.items.food;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.world.World;
import ru.BouH_.Main;
import ru.BouH_.entity.ieep.Hunger;
import ru.BouH_.entity.ieep.Thirst;
import ru.BouH_.zpm_recipes.PoisonousFoodRecipe;

public abstract class FoodZp extends ItemFood {
    private final FoodType foodType;

    public FoodZp(int p_i45339_1_, float p_i45339_2_, boolean p_i45339_3_, FoodType foodType, boolean createPoisonRecipe) {
        super(p_i45339_1_, p_i45339_2_, p_i45339_3_);
        if (createPoisonRecipe) {
            PoisonousFoodRecipe.addPoisonRecipe(CraftingManager.getInstance(), new ItemStack(this));
        }
        this.foodType = foodType;
    }

    public FoodType getFoodType() {
        return this.foodType;
    }

    public EnumAction getItemUseAction(ItemStack stack) {
        return this.getFoodType() == FoodType.DRINK ? EnumAction.drink : EnumAction.eat;
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            --stack.stackSize;
            world.playSoundAtEntity(player, "random.burp", 0.5F, Main.rand.nextFloat() * 0.1F + 0.9F);
            if (this.getItemUseAction(stack) == EnumAction.drink) {
                Thirst.getThirst(player).addThirst(getHealAmount(stack), getSaturationModifier(stack));
            } else {
                Hunger.getHunger(player).addHunger(this.getHealAmount(stack), this.getSaturationModifier(stack), true);
            }
        }
        return stack;
    }

    public enum FoodType {
        DRINK,
        FOOD
    }
}
