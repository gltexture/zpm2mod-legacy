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

package ru.BouH_.items.tools;

import cpw.mods.fml.relauncher.FMLLaunchHandler;
import net.minecraft.item.Item;
import net.minecraftforge.client.MinecraftForgeClient;
import ru.BouH_.items.gun.render.BinocularsItemRender;

public class ItemBinoculars extends Item {
    public ItemBinoculars(String unlocalizedName) {
        if (FMLLaunchHandler.side().isClient()) {
            MinecraftForgeClient.registerItemRenderer(this, BinocularsItemRender.instance);
        }
        this.setUnlocalizedName(unlocalizedName);
    }
}
