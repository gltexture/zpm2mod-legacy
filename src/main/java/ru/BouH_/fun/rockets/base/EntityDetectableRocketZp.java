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
import net.minecraft.world.World;

// IF YOU LOOK CLOSELY, YOU WILL SEE TONS OF THE SAME ROCKET CLASSES... RIT SHOULD BE REMASTERED
// TODO REMASTER
public abstract class EntityDetectableRocketZp extends EntityRocketOwnable {
    protected EntityDefenceRocketZp homingRocket;
    private int seekPunishment;

    public EntityDetectableRocketZp(World p_i1776_1_) {
        super(p_i1776_1_);
    }

    public EntityDetectableRocketZp(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_) {
        super(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_);
    }

    public EntityDetectableRocketZp(World p_i1756_1_, EntityLivingBase p_i1756_2_, float speed, float p_i1756_3_) {
        super(p_i1756_1_, p_i1756_2_, speed, p_i1756_3_);
    }

    public boolean equals(String owner) {
        return false;
    }

    public boolean canBeDetected() {
        return this.homingRocket == null || this.homingRocket.isDead;
    }

    public boolean isDetected() {
        return this.homingRocket != null;
    }

    public void setDetected(EntityDefenceRocketZp entityDefenceRocketZp) {
        entityDefenceRocketZp.rocketToDestroy = this;
        this.homingRocket = entityDefenceRocketZp;
    }
}
