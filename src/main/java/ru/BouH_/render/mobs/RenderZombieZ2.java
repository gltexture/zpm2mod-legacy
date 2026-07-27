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

package ru.BouH_.render.mobs;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelEnderman;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import ru.BouH_.Main;
import ru.BouH_.gameplay.client.ClientHandler;

@SideOnly(Side.CLIENT)
public class RenderZombieZ2 extends RenderLiving {
    public static final ResourceLocation vav = new ResourceLocation(Main.MODID + ":structures/misc/rbush2.struct");
    private final ModelEnderman endermanModel;

    public RenderZombieZ2() {
        super(new ModelEnderman(), 0.5F);
        this.endermanModel = (ModelEnderman) super.mainModel;
        this.setRenderPassModel(this.endermanModel);
    }

    public void doRender(EntityLiving p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_) {
        Minecraft mc = Minecraft.getMinecraft();
        if (p_76986_1_ != ClientHandler.instance.zombieTestSys) {
            return;
        }
        if (!mc.isGamePaused()) {
            super.doRender(p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
        }
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity p_110775_1_) {
        return vav;
    }
}