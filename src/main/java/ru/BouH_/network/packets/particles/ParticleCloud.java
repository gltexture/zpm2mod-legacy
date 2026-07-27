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
import ru.BouH_.entity.particle.EntityParticleColoredCloud;
import ru.BouH_.network.SimplePacket;

public final class ParticleCloud extends SimplePacket {
    public ParticleCloud() {
    }

    public ParticleCloud(double x, double y, double z, double ox, double oy, double oz, float cl, float cl2, float cl3, float scale, int count) {
        buf().writeDouble(x);
        buf().writeDouble(y);
        buf().writeDouble(z);
        buf().writeDouble(ox);
        buf().writeDouble(oy);
        buf().writeDouble(oz);
        buf().writeFloat(cl);
        buf().writeFloat(cl2);
        buf().writeFloat(cl3);
        buf().writeFloat(scale);
        buf().writeInt(count);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        double x = buf().readDouble(), y = buf().readDouble(), z = buf().readDouble(), ox = buf().readDouble(), oy = buf().readDouble(), oz = buf().readDouble();
        float cl = buf().readFloat(), cl2 = buf().readFloat(), cl3 = buf().readFloat(), scale = buf().readFloat();
        int count = buf().readInt();
        for (int i = 0; i < count; i++) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(player.worldObj, x, y, z, ox, oy, oz, new float[]{cl, cl2, cl3}, scale));
        }
    }
}