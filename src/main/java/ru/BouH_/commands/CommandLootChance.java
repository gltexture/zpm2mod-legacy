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

package ru.BouH_.commands;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import ru.BouH_.Main;

public class CommandLootChance extends CommandBase {

    @Override
    public String getCommandName() {
        return "setChance";
    }

    @Override
    public String getCommandUsage(ICommandSender commandSender) {
        return "/setChance <float>";
    }

    @Override
    public void processCommand(ICommandSender commandSender, String[] args) {
        if (commandSender instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) commandSender;
            if (args.length != 1) {
                throw new WrongUsageException(this.getCommandUsage(commandSender));
            }
            ItemStack stack = player.getHeldItem();
            if (stack != null && stack.hasTagCompound()) {
                ChatComponentTranslation chatComponentTranslation = new ChatComponentTranslation("set: " + MathHelper.clamp_float(Float.parseFloat(args[0]), 0, 1));
                chatComponentTranslation.getChatStyle().setColor(EnumChatFormatting.AQUA);
                player.addChatComponentMessage(chatComponentTranslation);
                stack.getTagCompound().getCompoundTag(Main.MODID).setFloat("chance", Float.parseFloat(args[0]));
            }
        }
    }
}

