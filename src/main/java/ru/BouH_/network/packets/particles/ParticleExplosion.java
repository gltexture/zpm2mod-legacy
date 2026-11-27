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

package ru.BouH_.network.packets.particles;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import ru.BouH_.Main;
import ru.BouH_.entity.particle.EntityParticleColoredCloud;
import ru.BouH_.entity.particle.EntityParticleFlame;
import ru.BouH_.network.SimplePacket;
import ru.BouH_.utils.SoundUtils;

public final class ParticleExplosion extends SimplePacket {
    public ParticleExplosion() {
    }

    public ParticleExplosion(double x, double y, double z, double explosionSize) {
        buf().writeDouble(x);
        buf().writeDouble(y);
        buf().writeDouble(z);
        buf().writeDouble(explosionSize);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        double x = buf().readDouble(), y = buf().readDouble(), z = buf().readDouble(), explosionSize = buf().readDouble();
        float volume = (float) Math.min(explosionSize * 2.5f, 16.0f);
        SoundUtils.playClientSound(x, y, z, Main.MODID + ":explosion", volume, 0.85F);
        SoundUtils.playClientSound(x, y, z, Main.MODID + ":explosion_far", Math.min(volume * 2.0f, 32.0f), 0.85F);
        for (int i = 0; i < 10 * explosionSize; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(player.worldObj, x + (i * 0.1f) * (Main.rand.nextGaussian() - Main.rand.nextGaussian()), y + (i * 0.1f) * (Main.rand.nextGaussian() - Main.rand.nextGaussian()) + 0.5f, z + (i * 0.1f) * (Main.rand.nextGaussian() - Main.rand.nextGaussian()), 0, 0, 0, new float[]{0.9f, 0.85f, 0.85f}, Math.min(Math.max((float) explosionSize * (0.25f + i * 0.002f), 2.0f), 20.0f)));
        }
        if (Minecraft.getMinecraft().gameSettings.fancyGraphics) {
            if (!player.worldObj.getBlock((int) x, (int) y, (int) z).getMaterial().isLiquid()) {
                for (int i = 0; i < 15 * explosionSize; i++) {
                    Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleFlame(player.worldObj, x + ((i * 0.15f) * (Main.rand.nextGaussian() - Main.rand.nextGaussian())) * 0.1f, y + ((i * 0.15f) * (Main.rand.nextGaussian() - Main.rand.nextGaussian())) * 0.1f + 0.5f, z + ((i * 0.15f) * (Main.rand.nextGaussian() - Main.rand.nextGaussian())) * 0.1f, (Main.rand.nextGaussian() - Main.rand.nextGaussian()) * 0.1f, (Main.rand.nextGaussian() - Main.rand.nextGaussian()) * 0.1f, (Main.rand.nextGaussian() - Main.rand.nextGaussian()) * 0.1f, Math.min(Math.max((float) explosionSize * (1.0f + i * 0.005f), 8.0f), 40.0f)));
                }
            }
        }
    }
}