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

package ru.BouH_.items.gambling;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import ru.BouH_.Main;
import ru.BouH_.achievements.AchievementManager;
import ru.BouH_.blocks.lootCases.EnumLootGroups;
import ru.BouH_.init.ItemsZp;
import ru.BouH_.tiles.loot_spawn.LootSpawnManager;

import java.util.ArrayList;
import java.util.List;

public class ItemOldBackpack2 extends Item {
    public ItemOldBackpack2(String unlocalizedName) {
        this.setUnlocalizedName(unlocalizedName);

    }
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        player.setItemInUse(stack, this.getMaxItemUseDuration(stack));
        return stack;
    }

    public int getMaxItemUseDuration(ItemStack stack) {
        return 10;
    }

    public EnumAction getItemUseAction(ItemStack stack) {
        return EnumAction.block;
    }

    public ItemStack onItemUseFinish(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            AchievementManager.instance.triggerAchievement(AchievementManager.instance.gambling, player);
            player.getEntityData().setInteger("cdThrow", 20);
            player.worldObj.playSoundAtEntity(player, Main.MODID + ":cloth", 1.0F, 0.9f + Main.rand.nextFloat() * 0.1f);
            if (Main.rand.nextFloat() <= 0.05f) {
                ItemStack itemStack = new ItemStack(ItemsZp.lockpick);
                if (!player.inventory.addItemStackToInventory(itemStack)) {
                    player.entityDropItem(itemStack, 1.0f);
                }
            } else {
                for (int i = 0; i < 2 + Main.rand.nextInt(3); i++) {
                    float f1 = Main.rand.nextFloat();
                    List<LootSpawnManager> list = new ArrayList<>(f1 <= 0.2f ? EnumLootGroups.Tier1Police.getLSP() : f1 <= 0.4f ? EnumLootGroups.Tier1Medicine.getLSP() : Main.rand.nextFloat() <= 0.5f ? EnumLootGroups.Tier1Food.getLSP() : f1 <= 0.9f ? EnumLootGroups.Tier1MegaCity.getLSP() : EnumLootGroups.Tier1Military.getLSP());
                    ItemStack itemStack = list.get(Main.rand.nextInt(list.size())).getRandomItemStack();
                    if (!player.inventory.addItemStackToInventory(itemStack)) {
                        player.entityDropItem(itemStack, 1.0f);
                    }
                }
            }
        }
        return null;
    }
}