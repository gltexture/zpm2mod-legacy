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
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import ru.BouH_.achievements.AchievementManager;
import ru.BouH_.entity.ieep.Thirst;

public class FoodVodka extends FoodZp {

    public FoodVodka(String unlocalizedName, int amount, float saturation, boolean isWolfFood, boolean createPoisonRecipe) {
        super(amount, saturation, isWolfFood, FoodType.DRINK, createPoisonRecipe);
        this.setUnlocalizedName(unlocalizedName);

    }

    @Override
    public ItemStack onItemUseFinish(ItemStack stack, World world, EntityPlayer player) {
        --stack.stackSize;
        if (!world.isRemote) {
            AchievementManager.instance.triggerAchievement(AchievementManager.instance.alcohol, player);
            Thirst.getThirst(player).addThirst(getHealAmount(stack), getSaturationModifier(stack));
            player.addPotionEffect(new PotionEffect(5, 300));
            player.addPotionEffect(new PotionEffect(9, 1800));
            player.addPotionEffect(new PotionEffect(33, 1200));
            player.addPotionEffect(new PotionEffect(29, 1200));
            player.getEntityData().setInteger("radiation", Math.max(player.getEntityData().getInteger("radiation") - 70, 0));
            player.getEntityData().setInteger("nausea", (player.getEntityData().getInteger("nausea") + 40));
        }
        return stack;
    }
}

