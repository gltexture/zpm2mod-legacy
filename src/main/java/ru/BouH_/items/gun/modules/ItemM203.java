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

package ru.BouH_.items.gun.modules;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import ru.BouH_.Main;
import ru.BouH_.entity.projectile.EntityGrenade40;
import ru.BouH_.items.gun.ammo.AAmmo;
import ru.BouH_.items.gun.base.AGunBase;
import ru.BouH_.items.gun.modules.base.ALauncherModuleBase;

import java.util.List;

public class ItemM203 extends ALauncherModuleBase {
    public ItemM203(String name, String shootSound, String reloadSound, int shootCd, int reloadCd, AAmmo aAmmo, int maxAmmo) {
        super(name, shootSound, reloadSound, shootCd, reloadCd, aAmmo, maxAmmo);
    }

    @SuppressWarnings("unchecked")
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, EntityPlayer playerIn, List tooltip, boolean advanced) {
        super.addInformation(stack, playerIn, tooltip, advanced);
        tooltip.add(EnumChatFormatting.GREEN + I18n.format("modifiers.description.grenade_launcher") + " " + this.getAmmo().getItemStackDisplayName(stack));
    }

    @Override
    public void shoot(AGunBase aGunBase, ItemStack stack, EntityPlayer player, float rotationPitch, float rotationYaw, boolean scoping) {
        player.getEntityData().setInteger("cdShoot", this.getShootCd());
        this.playShootSound(player);
        if (!player.worldObj.isRemote) {
            float inaccuracy = scoping ? 1.0f : 2.0f;
            EntityGrenade40 grenade = new EntityGrenade40(player.worldObj, player, 2.0f, inaccuracy);
            player.worldObj.spawnEntityInWorld(grenade);
        } else {
            if (player instanceof EntityPlayerSP) {
                aGunBase.addRecoil(3.0f, 3.0f);
            }
            this.getAAmmo().generateSmoke(player, stack, aGunBase, 18);
        }
    }

    @Override
    public boolean reload(AGunBase aGunBase, ItemStack stack, EntityPlayer player, boolean unReloading) {
        if (unReloading) {
            while (stack.getTagCompound().getCompoundTag(Main.MODID).getInteger("metaAmmo") > 0) {
                if (!player.inventory.addItemStackToInventory(new ItemStack(this.getAmmo()))) {
                    player.dropItemWithOffset(this.getAmmo(), 1, 1.0f);
                }
                stack.getTagCompound().getCompoundTag(Main.MODID).setInteger("metaAmmo", stack.getTagCompound().getCompoundTag(Main.MODID).getInteger("metaAmmo") - 1);
            }
        } else if (!stack.getTagCompound().getCompoundTag(Main.MODID).getBoolean("isJammed")) {
            while (stack.getTagCompound().getCompoundTag(Main.MODID).getInteger("metaAmmo") < this.getMaxAmmo() && (player.capabilities.isCreativeMode || player.inventory.consumeInventoryItem(this.getAmmo()))) {
                stack.getTagCompound().getCompoundTag(Main.MODID).setInteger("metaAmmo", stack.getTagCompound().getCompoundTag(Main.MODID).getInteger("metaAmmo") + 1);
            }
        }
        return true;
    }
}
