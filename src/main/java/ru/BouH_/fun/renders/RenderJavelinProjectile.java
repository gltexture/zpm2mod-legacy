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

package ru.BouH_.fun.renders;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import ru.BouH_.Main;

@SideOnly(Side.CLIENT)
public class RenderJavelinProjectile extends Render {

    private static final ResourceLocation resourceLocation = new ResourceLocation(Main.MODID + ":textures/entity/rocketJavelin.png");

    public void doRender(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_) {
        this.renderEntity(p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_9_);
    }

    private void renderEntity(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_9_) {
        this.bindEntityTexture(p_76986_1_);
        GL11.glPushMatrix();
        GL11.glTranslatef((float) p_76986_2_, (float) p_76986_4_, (float) p_76986_6_);
        GL11.glRotatef(p_76986_1_.prevRotationYaw + (p_76986_1_.rotationYaw - p_76986_1_.prevRotationYaw) * p_76986_9_ - 90.0F, 0.0F, 1.0F, 0.0F);
        GL11.glRotatef(p_76986_1_.prevRotationPitch + (p_76986_1_.rotationPitch - p_76986_1_.prevRotationPitch) * p_76986_9_, 0.0F, 0.0F, 1.0F);
        Tessellator tessellator = Tessellator.instance;
        float f2 = 0.0F;
        float f3 = 0.5F;
        float f4 = (float) (0) / 32.0F;
        float f5 = (float) (5) / 32.0F;
        float f6 = 0.0F;
        float f7 = 0.15625F;
        float f8 = (float) (5) / 32.0F;
        float f9 = (float) (10) / 32.0F;
        float f10 = 0.14F;
        float f11 = 0.12F;
        GL11.glEnable(GL12.GL_RESCALE_NORMAL);

        GL11.glScalef(f11, f10, f10);
        float f1 = 0;
        for (int i = 0; i < 4; ++i) {
            GL11.glPushMatrix();
            GL11.glRotatef(f1, 1.0F, 0.0F, 0.0F);
            GL11.glNormal3f(0.0F, 0.0F, f10);
            tessellator.startDrawingQuads();
            tessellator.addVertexWithUV(-0.5D, 4.0D, 0.0D, 0.0f, (float) (26) / 32.0F);
            tessellator.addVertexWithUV(0.5D, 4.0D, 0.0D, (float) (2) / 32.0F, (float) (26) / 32.0F);
            tessellator.addVertexWithUV(0.5D, -4.0D, 0.0D, (float) (2) / 32.0F, (float) (22) / 32.0F);
            tessellator.addVertexWithUV(-0.5D, -4.0D, 0.0D, 0.0f, (float) (22) / 32.0F);
            tessellator.draw();
            tessellator.startDrawingQuads();
            tessellator.addVertexWithUV(-0.5D, -4.0D, 0.0D, 0.0f, (float) (26) / 32.0F);
            tessellator.addVertexWithUV(0.5D, -4.0D, 0.0D, (float) (2) / 32.0F, (float) (26) / 32.0F);
            tessellator.addVertexWithUV(0.5D, 4.0D, 0.0D, (float) (2) / 32.0F, (float) (22) / 32.0F);
            tessellator.addVertexWithUV(-0.5D, 4.0D, 0.0D, 0.0f, (float) (22) / 32.0F);
            tessellator.draw();
            GL11.glPopMatrix();
            f1 += 45.0f;
        }

        GL11.glRotatef(45.0F, 1.0F, 0.0F, 0.0F);
        GL11.glNormal3f(f10, 0.0F, 0.0F);
        tessellator.startDrawingQuads();
        tessellator.addVertexWithUV(-7.0D, -2.0D, -2.0D, f6, f8);
        tessellator.addVertexWithUV(-7.0D, -2.0D, 2.0D, f7, f8);
        tessellator.addVertexWithUV(-7.0D, 2.0D, 2.0D, f7, f9);
        tessellator.addVertexWithUV(-7.0D, 2.0D, -2.0D, f6, f9);
        tessellator.draw();
        GL11.glNormal3f(-f10, 0.0F, 0.0F);
        tessellator.startDrawingQuads();
        tessellator.addVertexWithUV(-7.0D, 2.0D, -2.0D, f6, f8);
        tessellator.addVertexWithUV(-7.0D, 2.0D, 2.0D, f7, f8);
        tessellator.addVertexWithUV(-7.0D, -2.0D, 2.0D, f7, f9);
        tessellator.addVertexWithUV(-7.0D, -2.0D, -2.0D, f6, f9);
        tessellator.draw();
        for (int i = 0; i < 4; ++i) {
            GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glNormal3f(0.0F, 0.0F, f10);
            tessellator.startDrawingQuads();
            tessellator.addVertexWithUV(-8.0D, -2.0D, 0.0D, f2, f4);
            tessellator.addVertexWithUV(8.0D, -2.0D, 0.0D, f3, f4);
            tessellator.addVertexWithUV(8.0D, 2.0D, 0.0D, f3, f5);
            tessellator.addVertexWithUV(-8.0D, 2.0D, 0.0D, f2, f5);
            tessellator.draw();
        }

        GL11.glDisable(GL12.GL_RESCALE_NORMAL);
        GL11.glPopMatrix();
    }

    protected ResourceLocation getEntityTexture(Entity p_110775_1_) {
        return RenderJavelinProjectile.resourceLocation;
    }
}
