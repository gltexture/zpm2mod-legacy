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
import net.minecraft.client.particle.EntityExplodeFX;
import net.minecraft.entity.player.EntityPlayer;
import ru.BouH_.Main;
import ru.BouH_.network.SimplePacket;

public final class ParticleBookExplode extends SimplePacket {
    public ParticleBookExplode() {
    }

    public ParticleBookExplode(double x, double y, double z) {
        buf().writeDouble(x);
        buf().writeDouble(y);
        buf().writeDouble(z);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        double x = buf().readDouble(), y = buf().readDouble(), z = buf().readDouble();
        for (int i = 0; i < 10; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityExplodeFX(Minecraft.getMinecraft().thePlayer.worldObj, x + Main.rand.nextFloat(), y + Main.rand.nextFloat(), z + Main.rand.nextFloat(), (Main.rand.nextFloat() - Main.rand.nextFloat()) * 0.2f, 0.2, (Main.rand.nextFloat() - Main.rand.nextFloat()) * 0.2f));
        }
    }
}