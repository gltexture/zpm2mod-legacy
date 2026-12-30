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

package ru.BouH_.gameplay.client;

import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import org.lwjgl.opengl.GL11;
import ru.BouH_.Main;
import ru.BouH_.hook.server.EntityHook;
import ru.BouH_.items.gun.base.AGunBase;
import ru.BouH_.items.gun.base.EnumFireModes;
import ru.BouH_.items.gun.render.GunItemRender;
import ru.BouH_.moving.MovingInput;

@SideOnly(Side.CLIENT)
public class CrosshairManager {
    public static CrosshairManager instance = new CrosshairManager();
    public float strafe;
    public float strafePrev;
    public float bobbing;
    public float bobbingPrev;
    private float inaccuracyPrev;
    private float inaccuracy;

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent ev) {
        if (ev.phase == TickEvent.Phase.START) {
            this.inaccuracyPrev = this.inaccuracy;
            this.strafePrev = this.strafe;
            this.bobbingPrev = this.bobbing;
        }
    }

    public float strafeConst(float partial) {
        if (!Main.settingsZp.strafes.isFlag() || Minecraft.getMinecraft().gameSettings.hideGUI) {
            return 0;
        }
        return (this.strafePrev + (this.strafe - this.strafePrev) * partial) * -1.6f;
    }

    public void updateStrafe(float ticks) {
        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayerSP entityPlayerSP = mc.thePlayer;
        float f = entityPlayerSP.prevRenderArmYaw + (entityPlayerSP.renderArmYaw - entityPlayerSP.prevRenderArmYaw) * ticks;
        float f1 = MathHelper.clamp_float(entityPlayerSP.moveStrafing * 1.5f + (entityPlayerSP.rotationYaw - f) * 0.1f, -2.5f, 2.5f);
        float f2 = Math.max(f1 * 0.3f, 0.5f);
        if (entityPlayerSP.onGround) {
            float i = MathHelper.sqrt_float((float) (entityPlayerSP.motionX * entityPlayerSP.motionX + entityPlayerSP.motionZ * entityPlayerSP.motionZ));
            f1 += entityPlayerSP.isSprinting() ? MathHelper.cos(entityPlayerSP.ticksExisted * 0.5f) * i * 6.0f : MathHelper.cos(entityPlayerSP.ticksExisted * 0.4f) * i * 4.0f;
        }
        if (this.strafe < f1) {
            this.strafe = Math.min(this.strafePrev + f2, f1);
        } else if (this.strafe > f1) {
            this.strafe = Math.max(this.strafePrev - f2, f1);
        }
        if (entityPlayerSP.onGround || entityPlayerSP.getHealth() <= 0.0f) {
            if (this.bobbing != 0) {
                if (Main.settingsZp.strafes.isFlag()) {
                    entityPlayerSP.cameraPitch -= (-1.0f + this.bobbing);
                }
            }
            this.bobbing = 0;
        } else {
            this.bobbing = MathHelper.clamp_float((float) entityPlayerSP.motionY * 5.0f, -2.0f, 2.0f);
        }
        Minecraft.getMinecraft().entityRenderer.camRoll = CrosshairManager.instance.strafeConst(ticks) + GunItemRender.instance.getScreenShake();
    }


    // IN ~2022 I KNEW EVERY STROKE HERE, BUT 5 YEARS LATER..... GOOD LUCK, IF YOU WILL REMASTER :)
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onOverlayRender(RenderGameOverlayEvent.Pre ev) {
        int scaledWidth = ev.resolution.getScaledWidth();
        int scaledHeight = ev.resolution.getScaledHeight();
        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayerSP entityPlayerSP = mc.thePlayer;
        if (ev.type == RenderGameOverlayEvent.ElementType.CHAT) {
            if (RenderManager.hideHud) {
                ev.setCanceled(true);
            }
        }
        if (Minecraft.getMinecraft().gameSettings.thirdPersonView == 0) {
            if (ev.type == RenderGameOverlayEvent.ElementType.CROSSHAIRS) {
                ev.setCanceled(true);
                if (!RenderManager.hideHud) {
                    float inaccuracyConst;
                    float inaccuracy = 0.0f;
                    if (entityPlayerSP.getHeldItem() != null && entityPlayerSP.getHeldItem().hasTagCompound() && entityPlayerSP.getHeldItem().getItem() instanceof AGunBase) {
                        ItemStack stack = mc.thePlayer.getHeldItem();
                        AGunBase aGunBase = (AGunBase) mc.thePlayer.getHeldItem().getItem();
                        double inaccuracyStatic = (GunItemRender.instance.isInScope() ? aGunBase.getInaccuracyInAim() : aGunBase.getInaccuracy()) * Main.settingsZp.dynamicStr.getValue() + 1.0f;
                        if (aGunBase.getCurrentFireMode(stack) == EnumFireModes.LAUNCHER) {
                            inaccuracyStatic = Main.settingsZp.dynamicStr.getValue() + 1.0f;
                        }
                        inaccuracy = (float) Math.max(inaccuracyStatic * aGunBase.inaccuracyModifier(entityPlayerSP, stack, GunItemRender.instance.isInScope()), 0);
                        if (entityPlayerSP.getEntityData().getInteger("cdShoot") > 0) {
                            inaccuracy += (float) (Math.max(aGunBase.getRecoilVertical(), aGunBase.getRecoilHorizontal()) * Main.settingsZp.dynamicStr.getValue());
                        }
                        if (!aGunBase.canActivateCross(stack, entityPlayerSP)) {
                            inaccuracy = 0;
                        }
                    }
                    if (this.inaccuracy < inaccuracy) {
                        this.inaccuracy = Math.min(this.inaccuracyPrev + 5.0f, inaccuracy);
                    } else if (this.inaccuracy > inaccuracy) {
                        this.inaccuracy = Math.max(this.inaccuracyPrev - 5.0f, inaccuracy);
                    }
                    inaccuracyConst = (float) (Math.min(this.inaccuracyPrev + (this.inaccuracy - this.inaccuracyPrev) * ev.partialTicks, 125.0f) * Main.settingsZp.dynamicStr.getValue());

                    if (mc.currentScreen == null) {
                        GL11.glPushMatrix();
                        if (Main.settingsZp.crossEffect.isFlag()) {
                            OpenGlHelper.glBlendFunc(GL11.GL_ONE_MINUS_DST_COLOR, GL11.GL_ONE_MINUS_SRC_COLOR, 1, 0);
                        }
                        GL11.glColor4d(Main.settingsZp.crossRed.getValue(), Main.settingsZp.crossGreen.getValue(), Main.settingsZp.crossBlue.getValue(), 1.0);
                        double l = Main.settingsZp.length.getValue();
                        double d = Main.settingsZp.distance.getValue();
                        double cx = scaledWidth / 2.0;
                        double cy = scaledHeight / 2.0;
                        double thickness = Math.max(1.0, Math.round(1.0));
                        if (Main.settingsZp.dot.isFlag()) {
                            this.drawCross(cx, cy, cx + thickness, cy + thickness);
                        }

                        double x;
                        double y;

                        x = cx - l - d;
                        this.drawCross(x - inaccuracyConst, cy, x + l - inaccuracyConst, cy + thickness);
                        x = cx + 1 + d;
                        this.drawCross(x + inaccuracyConst, cy, x + l + inaccuracyConst, cy + thickness);
                        y = cy - l - d;
                        this.drawCross(cx, y - inaccuracyConst, cx + thickness, y + l - inaccuracyConst);
                        y = cy + 1 + d;
                        this.drawCross(cx, y + inaccuracyConst, cx + thickness, y + l + inaccuracyConst);
                        GL11.glPopMatrix();
                    }
                }
            }
        } else {
            this.inaccuracy = 0;
            this.inaccuracyPrev = 0;
        }
    }

    private void drawCross(double x1, double y1, double x2, double y2) {
        double minX = Math.min(x1, x2);
        double maxX = Math.max(x1, x2);
        double minY = Math.min(y1, y2);
        double maxY = Math.max(y1, y2);

        Tessellator tessellator = Tessellator.instance;

        GL11.glEnable(GL11.GL_BLEND);
        GL11.glDisable(GL11.GL_TEXTURE_2D);

        tessellator.startDrawingQuads();
        tessellator.addVertex(minX, minY, 0.0D);
        tessellator.addVertex(minX, maxY, 0.0D);
        tessellator.addVertex(maxX, maxY, 0.0D);
        tessellator.addVertex(maxX, minY, 0.0D);
        tessellator.draw();

        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glDisable(GL11.GL_BLEND);
    }
}
