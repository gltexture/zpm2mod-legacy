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

package ru.BouH_.network.packets.nbt;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import ru.BouH_.achievements.AchievementManager;
import ru.BouH_.achievements.AchievementZp;
import ru.BouH_.network.SimplePacket;
import ru.BouH_.render.gui.GuiInGameMenuZp;
import ru.BouH_.skills.SkillManager;
import ru.BouH_.skills.SkillZp;

public class PacketAchSkillData extends SimplePacket {

    public PacketAchSkillData() {
    }

    public PacketAchSkillData(int entId, NBTTagCompound nbtTagCompound, boolean b0, boolean b1, boolean b2) {
        buf().writeInt(entId);
        buf().writeBoolean(b0);
        buf().writeBoolean(b1);
        buf().writeBoolean(b2);
        ByteBufUtils.writeTag(buf(), nbtTagCompound);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void client(EntityPlayer player) {
        int id = buf().readInt();
        boolean b0 = buf().readBoolean();
        boolean b1 = buf().readBoolean();
        boolean b2 = buf().readBoolean();
        NBTTagCompound nbtTagCompound = ByteBufUtils.readTag(buf());
        GuiInGameMenuZp.skillsCrafts = b0;
        GuiInGameMenuZp.skillsProgression = b1;
        GuiInGameMenuZp.achievementsEnabled = b2;
        if (player.worldObj.getEntityByID(id) != null) {
            EntityPlayer pl = (EntityPlayer) player.worldObj.getEntityByID(id);
            for (AchievementZp achievementZp : AchievementManager.instance.getAchievementZpList()) {
                if (nbtTagCompound.hasKey(achievementZp.getNBT())) {
                    pl.getEntityData().setByte(achievementZp.getNBT(), nbtTagCompound.getByte(achievementZp.getNBT()));
                }
            }
            for (SkillZp skillZp : SkillManager.instance.getSkillZpList()) {
                if (nbtTagCompound.hasKey(skillZp.getNBT())) {
                    pl.getEntityData().setInteger(skillZp.getNBT(), nbtTagCompound.getInteger(skillZp.getNBT()));
                }
            }
        }
    }
}