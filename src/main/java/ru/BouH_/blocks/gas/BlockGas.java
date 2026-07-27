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

package ru.BouH_.blocks.gas;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import ru.BouH_.entity.particle.EntityParticleColoredCloud;

import java.util.Random;

public class BlockGas extends BlockGasBase {
    public BlockGas() {
        super();
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void randomDisplayTick(World world, int x, int y, int z, Random rand) {
        if (rand.nextFloat() < 0.02f) {
            Minecraft.getMinecraft().effectRenderer.addEffect(new EntityParticleColoredCloud(Minecraft.getMinecraft().thePlayer.worldObj, x + rand.nextFloat(), y + rand.nextFloat(), z + rand.nextFloat(), 0, 0.1, 0, new float[]{0.3f, 0.8f, 0.3f}, 1.2f - rand.nextFloat() * 0.4f));
        }
    }
}
