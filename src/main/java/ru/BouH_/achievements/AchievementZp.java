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

package ru.BouH_.achievements;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;

public class AchievementZp {
    public static int globalId;
    private final int id;
    private final TierEnum tierEnum;
    private final String unlocalizedName;
    private final String unlocalizedDescription;
    @SideOnly(Side.CLIENT)
    private Item logo;

    public AchievementZp(TierEnum tierEnum, String unlocalizedName, String unlocalizedDescription) {
        this.id = AchievementZp.globalId++;
        this.tierEnum = tierEnum;
        this.unlocalizedName = unlocalizedName;
        this.unlocalizedDescription = unlocalizedDescription;
    }

    public String getNBT() {
        return "ach_zp_" + this.getId();
    }

    @SideOnly(Side.CLIENT)
    public Item getLogo() {
        return this.logo;
    }

    @SideOnly(Side.CLIENT)
    public void setLogo(Item logo) {
        this.logo = logo;
    }

    public void trigger(EntityPlayer entityPlayer) {
        entityPlayer.getEntityData().setByte(this.getNBT(), (byte) 1);
    }

    public TierEnum getLvlEnum() {
        return this.tierEnum;
    }

    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }

    public String getUnlocalizedDescription() {
        return this.unlocalizedDescription;
    }

    @SideOnly(Side.CLIENT)
    public String getName() {
        return I18n.format(this.unlocalizedName);
    }

    @SideOnly(Side.CLIENT)
    public String getDescription() {
        return I18n.format(this.unlocalizedDescription);
    }

    public int getId() {
        return this.id;
    }
}
