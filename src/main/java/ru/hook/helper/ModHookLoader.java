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

package ru.hook.helper;

import cpw.mods.fml.relauncher.FMLLaunchHandler;
import ru.hook.minecraft.HookLoader;
import ru.hook.minecraft.PrimaryClassTransformer;

public class ModHookLoader extends HookLoader {
    public static boolean GRAVITY_FIX_DISABLE_FALL_HOOK = false;

    @Override
    public String[] getASMTransformerClass() {
        return new String[]{PrimaryClassTransformer.class.getName(), com.bloodnbonesgaming.blockphysics.asm.ClassTransformer.class.getName()};
    }

    @Override
    public void registerHooks() {
        if (FMLLaunchHandler.side().isClient()) {
            registerHookContainer("ru.BouH_.hook.client.BlockHook");
            registerHookContainer("ru.BouH_.hook.client.MiscHook");
            registerHookContainer("ru.BouH_.hook.client.ItemHook");
            registerHookContainer("ru.BouH_.hook.client.FXHook");
            registerHookContainer("ru.BouH_.hook.client.ModelHook");
            registerHookContainer("ru.BouH_.hook.client.RenderBlockHook");
        }
        registerHookContainer("ru.BouH_.hook.server.MiscHook");
        registerHookContainer("ru.BouH_.hook.server.ItemHook");
        registerHookContainer("ru.BouH_.hook.server.EntityHook");
        registerHookContainer("ru.BouH_.hook.server.VillagerHook");
        registerHookContainer("ru.BouH_.hook.server.BlockHook");
        //try {
        //    Class.forName("com.bloodnbonesgaming.blockphysics.asm.modules.ModuleWorldClass");
        //} catch (Exception e) {
       // registerHookContainer("ru.BouH_.hook.server.ExplosionHook");
        //}
        try {
            Class.forName("com.hbm.dim.CelestialBody");
            ModHookLoader.GRAVITY_FIX_DISABLE_FALL_HOOK = true;
        } catch (Exception e) {
            ModHookLoader.GRAVITY_FIX_DISABLE_FALL_HOOK = false;
        }
        registerHookContainer("ru.BouH_.hook.both.MathHook");
    }
}
