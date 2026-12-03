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
import net.minecraft.world.World;
import ru.BouH_.Main;
import ru.BouH_.entity.particle.EntityParticleColoredCloud;
import ru.BouH_.entity.particle.EntityParticleFlame;
import ru.BouH_.network.SimplePacket;
import ru.BouH_.utils.SoundUtils;

import java.util.Random;

public final class ParticleNuclear extends SimplePacket {
    public ParticleNuclear() {
    }

    public ParticleNuclear(double x, double y, double z, double explosionSize) {
        buf().writeDouble(x);
        buf().writeDouble(y);
        buf().writeDouble(z);
        buf().writeDouble(explosionSize);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        double x = buf().readDouble(), y = buf().readDouble(), z = buf().readDouble(), explosionSize = buf().readDouble();
        spawnNuclearMushroom(x, y, z, player.worldObj);
    }

    @SideOnly(Side.CLIENT)
    public void spawnNuclearMushroom(double posX, double posY, double posZ, World worldObj) {
        Random random = worldObj.rand;

        double centerX = posX;
        double centerY = posY;
        double centerZ = posZ;

        for (int i = 0; i < 240; i++) {
            double height = random.nextDouble() * 256.0;
            double angle = random.nextDouble() * Math.PI * 2.0;
            double radius = 0.5 + random.nextDouble() * (height * 0.2);

            double x = centerX + Math.cos(angle) * radius;
            double y = centerY + height;
            double z = centerZ + Math.sin(angle) * radius;

            double motionX = Math.cos(angle) * (0.05 + random.nextDouble() * 0.3);
            double motionY = 0.15 + random.nextDouble() * 0.3;
            double motionZ = Math.sin(angle) * (0.05 + random.nextDouble() * 0.3);

            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(worldObj, 300 + Main.rand.nextInt(100), x, y, z, motionX, motionY, motionZ, new float[]{0.8f, 0.8f, 0.8f}, 20.0F + random.nextFloat() * 3.0F));
        }

        for (int ring = 0; ring < 5; ring++) {
            double radius = 6.0 + ring * 1.8;
            double height = 200.0f + ring * 0.8;

            int particleCount = 120 + ring * 15;

            for (int i = 0; i < particleCount; i++) {
                double angle = random.nextDouble() * Math.PI * 2.0;

                double x = centerX + Math.cos(angle) * radius;
                double y = centerY + height + random.nextDouble() * 2.0;
                double z = centerZ + Math.sin(angle) * radius;

                double motionX = Math.cos(angle) * (0.12 + random.nextDouble() * 2.85);
                double motionY = 0.08 + random.nextDouble() * 0.3;
                double motionZ = Math.sin(angle) * (0.12 + random.nextDouble() * 2.85);

                Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(worldObj, 300 + Main.rand.nextInt(100), x, y, z, motionX, motionY, motionZ, new float[]{0.9f, 0.9f, 0.9f}, 32.0F + random.nextFloat() * 4.0F));
            }
        }
    }
}