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

package ru.BouH_.notifications;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IChatComponent;
import ru.BouH_.Main;
import ru.BouH_.achievements.AchievementZp;
import ru.BouH_.skills.SkillZp;

import java.util.ArrayDeque;
import java.util.Deque;

@SideOnly(Side.CLIENT)
public class NotificationManager {
    public static NotificationManager instance = new NotificationManager();
    private final Deque<INotification> notificationAchievementDeque = new ArrayDeque<>();

    public NotificationManager() {

    }

    public void setNotificationMessage(EntityPlayer entityPlayer, IChatComponent chatComponentText) {
        if (Main.settingsZp.notificationChat.isFlag()) {
            entityPlayer.addChatMessage(chatComponentText);
        }
    }

    public void triggerNotification(AchievementZp achievementZp) {
        this.triggerNotification(new NotificationAchievement(achievementZp));
    }

    public void triggerNotification(SkillZp skillZp, int lvl) {
        this.triggerNotification(new NotificationSkill(skillZp, lvl));
    }

    public void triggerNotification(SkillZp skillZp, boolean many) {
        this.triggerNotification(new NotificationNewRecipe(skillZp, many));
    }

    public void triggerNotification(INotification iNotification) {
        if (Main.settingsZp.notificationHud.isFlag()) {
            this.notificationAchievementDeque.add(iNotification);
        }
    }

    public INotification popNotification() {
        return this.getNotificationDeque().pop();
    }

    public boolean canPop() {
        return !this.getNotificationDeque().isEmpty();
    }

    public Deque<INotification> getNotificationDeque() {
        return this.notificationAchievementDeque;
    }
}
