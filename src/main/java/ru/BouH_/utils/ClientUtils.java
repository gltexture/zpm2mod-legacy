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

package ru.BouH_.utils;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import ru.BouH_.init.ItemsZp;
import ru.BouH_.items.gun.base.AGunBase;
import ru.BouH_.items.gun.modules.ItemNVScope;
import ru.BouH_.items.gun.modules.ItemScope;
import ru.BouH_.items.gun.modules.base.EnumModule;
import ru.BouH_.items.gun.modules.base.ModuleInfo;
import ru.BouH_.items.gun.render.GunItemRender;

public class ClientUtils {
    @SideOnly(Side.CLIENT)
    public static boolean isClientInNVG() {
        Minecraft mc = Minecraft.getMinecraft();
        return mc.gameSettings.thirdPersonView == 0 && EntityUtils.isInArmor(mc.thePlayer, ItemsZp.pnv, null, null, null);
    }

    @SideOnly(Side.CLIENT)
    public static boolean isClientInNightVisionScope() {
        Minecraft mc = Minecraft.getMinecraft();
        ItemStack stack = mc.thePlayer.getHeldItem();
        if (stack != null && stack.getItem() instanceof AGunBase) {
            AGunBase aGunBase = (AGunBase) stack.getItem();
            if (GunItemRender.instance.getTicksAfterScoping() == 3 && aGunBase.isPlayerInOpticScope(stack)) {
                ModuleInfo modScope = aGunBase.getCurrentModule(stack, EnumModule.SCOPE);
                ItemScope itemScope = ((ItemScope) modScope.getMod());
                return Minecraft.getMinecraft().entityRenderer.itemRenderer.equippedProgress == 1 && itemScope instanceof ItemNVScope;
            }
        }
        return false;
    }
}
