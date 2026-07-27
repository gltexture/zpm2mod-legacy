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
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IIcon;
import ru.BouH_.Main;
import ru.BouH_.entity.ieep.PlayerMiscData;
import ru.BouH_.items.gun.modules.base.EnumModule;
import ru.BouH_.items.gun.modules.base.ItemModule;

public class ItemBipod extends ItemModule {
    @SideOnly(Side.CLIENT)
    private IIcon getIconBipodActive;

    public ItemBipod(String name) {
        super(name, EnumModule.UNDERBARREL);
    }

    @SideOnly(Side.CLIENT)
    public void registerIcons(IIconRegister register) {
        super.registerIcons(register);
        this.getIconBipodActive = register.registerIcon(Main.MODID + ":mod/bipod_active");
    }

    @SideOnly(Side.CLIENT)
    public IIcon getIconBipodActive() {
        return this.getIconBipodActive;
    }

    public float getModifiedVerticalRecoil(EntityPlayer player, boolean inZoom) {
        return PlayerMiscData.getPlayerData(player).isLying() ? this.recoilVerticalModifier : 0.0f;
    }

    public float getModifiedHorizontalRecoil(EntityPlayer player, boolean inZoom) {
        return PlayerMiscData.getPlayerData(player).isLying() ? this.recoilHorizontalModifier : 0.0f;
    }

    public float getModifiedInaccuracy(EntityPlayer player, boolean inZoom) {
        return PlayerMiscData.getPlayerData(player).isLying() ? this.inaccuracyModifier : 0.0f;
    }

    public float getModifiedStability(EntityPlayer player, boolean inZoom) {
        return PlayerMiscData.getPlayerData(player).isLying() ? this.stabilityModifier : 0.0f;
    }
}
