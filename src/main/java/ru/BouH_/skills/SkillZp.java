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

package ru.BouH_.skills;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.Item;

public class SkillZp {
    public static int globalId;
    private final int id;
    private final String unlocalizedName;
    @SideOnly(Side.CLIENT)
    private Item logo;

    public SkillZp(String unlocalizedName) {
        this.id = SkillZp.globalId++;
        this.unlocalizedName = unlocalizedName;
    }

    public String getNBT() {
        return "skill_zp_" + this.getId();
    }

    @SideOnly(Side.CLIENT)
    public Item getLogo() {
        return this.logo;
    }

    @SideOnly(Side.CLIENT)
    public void setLogo(Item logo) {
        this.logo = logo;
    }

    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }

    public String getDescription() {
        return I18n.format(this.getUnlocalizedName() + ".desc");
    }

    @SideOnly(Side.CLIENT)
    public String getName() {
        return I18n.format(this.unlocalizedName);
    }

    public int getId() {
        return this.id;
    }
}
