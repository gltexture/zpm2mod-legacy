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

package ru.BouH_.tiles;

import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import ru.BouH_.ConfigZp;
import ru.BouH_.Main;

public class TilePumpkin extends TileEntity {
    private long timer;

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.setLong("timer", this.timer);
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        timer = nbt.getLong("timer");
    }

    @Override
    public void updateEntity() {
        if (!this.worldObj.isRemote) {
            if (this.timer == 0) {
                this.timer = this.worldObj.getTotalWorldTime() + Main.rand.nextInt(501);
            }
            int i = 12000;
            if (ConfigZp.longDays) {
                i = (int) (i * 0.75f);
            }
            if (ConfigZp.longNights) {
                i = (int) (i * 0.75f);
            }
            if (this.timer <= this.worldObj.getTotalWorldTime() - i) {
                this.worldObj.setBlock(this.xCoord, this.yCoord, this.zCoord, Blocks.pumpkin, this.getBlockMetadata(), 2);
                this.worldObj.updateAllLightTypes(this.xCoord, this.yCoord, this.zCoord);
                this.worldObj.playSoundEffect(this.xCoord, this.yCoord, this.zCoord, "random.fizz", 1.0F, 2.6F + (Main.rand.nextFloat() - Main.rand.nextFloat()) * 0.8F);
            }
        }
    }
}

