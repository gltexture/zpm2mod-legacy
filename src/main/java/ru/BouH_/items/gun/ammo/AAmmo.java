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

package ru.BouH_.items.gun.ammo;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import ru.BouH_.items.gun.base.AGunBase;
import ru.BouH_.items.gun.render.Shell;

public abstract class AAmmo {
    private final float volume;
    private final Shell shell;
    private final Item item;

    public AAmmo(Item item, Shell shell, float volume) {
        this.item = item;
        this.volume = volume;
        this.shell = shell;
    }

    public abstract void generateSmoke(EntityPlayer player, ItemStack stack, AGunBase aGunBase, int count);

    public float getVolume() {
        return Math.min(this.volume, 16);
    }

    public Shell getShell() {
        return this.shell;
    }

    public Item getItem() {
        return this.item;
    }
}
