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

package ru.BouH_.fun.rockets.base;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import ru.BouH_.entity.projectile.EntityRocketZPBase;
import ru.BouH_.network.NetworkHandler;
import ru.BouH_.network.packets.fun.PacketRocketOwner;

// IF YOU LOOK CLOSELY, YOU WILL SEE TONS OF THE SAME ROCKET CLASSES... RIT SHOULD BE REMASTERED
// TODO REMASTER
public abstract class EntityRocketOwnable extends EntityRocketZPBase implements IOwner {
    private String owner = "";

    public EntityRocketOwnable(World p_i1776_1_) {
        super(p_i1776_1_);
    }

    public EntityRocketOwnable(World p_i1777_1_, EntityLivingBase p_i1777_2_, float speed, float inac) {
        super(p_i1777_1_, p_i1777_2_, speed, inac);
    }

    public EntityRocketOwnable(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_) {
        super(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_);
    }

    public String getOwner() {
        return this.owner;
    }

    public void setOwner(String owner) {
        if (!this.worldObj.isRemote) {
            EntityPlayerMP entityPlayer = (EntityPlayerMP) this.worldObj.getPlayerEntityByName(owner);
            if (entityPlayer != null) {
                NetworkHandler.NETWORK.sendTo(new PacketRocketOwner(this.getEntityId()), entityPlayer);
            }
        }
        this.owner = owner;
    }

    public boolean equals(String owner) {
        return !owner.isEmpty() && !this.getOwner().isEmpty() && this.getOwner().equals(owner);
    }
}
