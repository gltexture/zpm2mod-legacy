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

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import ru.BouH_.Main;
import ru.BouH_.items.gun.modules.base.EnumModule;
import ru.BouH_.items.gun.modules.base.ItemModule;

public class ItemScope extends ItemModule {
    private final float fov;
    private final ResourceLocation resourceLocation;

    public ItemScope(String name, String textureName, float fov) {
        super(name, EnumModule.SCOPE);
        this.fov = fov;
        this.resourceLocation = new ResourceLocation(Main.MODID + ":textures/gui/" + textureName + ".png");
    }

    public ResourceLocation getScopeGuiLocation() {
        return this.resourceLocation;
    }

    public float getFov() {
        return this.fov;
    }

    public float getModifiedInaccuracy(EntityPlayer player, boolean inZoom) {
        return inZoom ? this.inaccuracyModifier : 0.0f;
    }
}
