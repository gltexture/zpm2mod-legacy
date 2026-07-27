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

package ru.BouH_.effects;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import ru.BouH_.gameplay.client.RenderManager;

public class EffectAdrenaline extends Potion {
    public EffectAdrenaline(int Id, boolean isBad, int color) {
        super(Id, isBad, color);
        this.setPotionName("effect.adrenaline");
        this.setIconIndex(5, 0);
    }

    @Override
    public boolean isReady(int time, int mod) {
        return true;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public int getStatusIconIndex() {
        Minecraft.getMinecraft().renderEngine.bindTexture(RenderManager.effectIcons);
        return super.getStatusIconIndex();
    }

    @SubscribeEvent
    public void onHurt(LivingHurtEvent ev) {
        if (ev.source.getEntity() instanceof EntityPlayer) {
            EntityPlayer pl = (EntityPlayer) ev.source.getEntity();
            if (pl.getActivePotionEffect(this) != null) {
                ev.entityLiving.hurtResistantTime = 18;
            }
        }
    }
}
