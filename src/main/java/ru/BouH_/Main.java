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

package ru.BouH_;

import com.bloodnbonesgaming.blockphysics.BlockPhysics;
import com.bloodnbonesgaming.blockphysics.ModBlockPhysicsCompat;
import cpw.mods.fml.common.FMLLog;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.*;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.FMLLaunchHandler;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.client.Minecraft;
import ru.BouH_.commands.*;
import ru.BouH_.options.SettingsZp;
import ru.BouH_.options.zm.SettingsZombieMiningZp;
import ru.BouH_.proxy.CommonProxy;
import ru.BouH_.weather.base.WeatherHandler;
import ru.BouH_.weather.managers.WeatherFogManager;
import ru.BouH_.weather.managers.WeatherRainManager;
import ru.BouH_.world.generator.DynamicEventsGenerator;
import ru.BouH_.world.generator.cities.SpecialGenerator;
import ru.BouH_.world.ore.CopperGen;
import ru.BouH_.world.ore.DiamondGen;
import ru.BouH_.world.ore.TitanGen;
import ru.BouH_.world.ore.UranGen;
import ru.hook.helper.ModHookLoader;

import java.io.File;
import java.util.Calendar;
import java.util.Random;


/*
!!!!WARNING!!!!
As a developer, I must point out that the code for this mod is of very poor quality (legacy code). If you intend to use it seriously in your own projects, be sure to thoroughly check critical structures for bugs and backdoors. Good luck!
!!!!WARNING!!!!v

26.11.26: FUTURE MODDERS, THIS MOD SHOULD BE 70% REWRITTEN (AT LEAST)!
26.11.26: I FELL IN NOSTALGIC, RETROSPECTED THE CODE.... AND MADE SOME COMMS IN ZP2 PROJ... :D
 */

@Mod(modid = Main.MODID, name = Main.MODNAME, version = Main.VERSION)
public class Main implements Thread.UncaughtExceptionHandler {
    public static final String MODNAME = "Zombie Plague Mod 2";
    public static final String MODID = "zombieplague2";
    public static final String VERSION = "1.7.0";
    public static SettingsZp settingsZp;
    public static SettingsZombieMiningZp settingsZombieMiningZp;
    public static ConfigZp configZp = new ConfigZp();
    @SidedProxy(clientSide = "ru.BouH_.proxy.ClientProxy", serverSide = "ru.BouH_.proxy.CommonProxy")
    public static CommonProxy proxy;

    @Mod.Instance("zombieplague2")
    public static Main instance;
    public static Random rand = new Random();
    static String[] nothingToSeeHere = new String[7];
    public static ModStatus modStatus = ModStatus.DEV;

    static {
        nothingToSeeHere[0] = "****************************************";
        nothingToSeeHere[1] = "* Zombie Plague Mod 2                  *";
        nothingToSeeHere[2] = "* Made by: gltexture                   *";
        nothingToSeeHere[3] = "* Ds:    https://discord.gg/bb6AaU6Taw *";
        nothingToSeeHere[4] = "* Contact me, if you found a bug!      *";
        nothingToSeeHere[5] = "* Thanks for your attention:)          *";
        nothingToSeeHere[6] = "****************************************";
    }

    public static boolean isNewYear() {
        Calendar calendar = Calendar.getInstance();
        return (calendar.get(Calendar.MONTH) + 1 == 12 && calendar.get(Calendar.DATE) >= 14) || (calendar.get(Calendar.MONTH) + 1 == 1 && calendar.get(Calendar.DATE) <= 3);
    }

    public static boolean isHalloween() {
        Calendar calendar = Calendar.getInstance();
        return (calendar.get(Calendar.MONTH) + 1 == 10 && calendar.get(Calendar.DATE) >= 14) || (calendar.get(Calendar.MONTH) + 1 == 11 && calendar.get(Calendar.DATE) <= 3);
    }

    public static boolean isApril1() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(Calendar.MONTH) + 1 == 4 && calendar.get(Calendar.DATE) <= 3;
    }
    @EventHandler
    public void preInit(FMLPreInitializationEvent event) throws IllegalAccessException {
        if (FMLLaunchHandler.side() == Side.CLIENT && Minecraft.getMinecraft().gameSettings.renderDistanceChunks > 16) {
            Minecraft.getMinecraft().gameSettings.renderDistanceChunks = 16;
        }
        // IN ~2023 I WAS VERY PROUD ABOUT THIS SYSTEM....
        WeatherHandler.instance.rainManagerMap.put(0, new WeatherRainManager("0_rain", 0));
        WeatherHandler.instance.fogManagerMap.put(0, new WeatherFogManager("0_fog", 0));
        WeatherHandler.instance.rainManagerMap.put(2, new WeatherRainManager("2_rain", 2));
        WeatherHandler.instance.fogManagerMap.put(2, new WeatherFogManager("2_fog", 2));


        // DONT TOUCH THE ORDER!!!! ITLL BREAK
        configZp.register();
        proxy.registerStackData();
        proxy.registerBaseZp();
        proxy.registerGen();
        proxy.registerRenders();
        proxy.registerDispenses();
        proxy.registerEffects();
        proxy.registerEvents();
        proxy.registerCrafts();
        proxy.registerKeyBindings();
        proxy.registerTileEntities();

        {
            if (ModHookLoader.BNB_LIBRARY_LOADED) {
                BlockPhysics.initialize(event);
                ModBlockPhysicsCompat.register();
            }
        }
    }

    @EventHandler
    public void init(FMLInitializationEvent event) throws Exception {
        GameRegistry.registerWorldGenerator(new TitanGen(), 30);
        GameRegistry.registerWorldGenerator(new DiamondGen(), 40);
        GameRegistry.registerWorldGenerator(new UranGen(), 20);
        GameRegistry.registerWorldGenerator(new CopperGen(), 20);
    }

    @SuppressWarnings("all")
    @EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        try {
            Class.forName("com.gamerforea.eventhelper.util.EventUtils");
        } catch (ClassNotFoundException e) {
            FMLLog.bigWarning("EventUtils not found");
        }
        event.registerServerCommand(new CommandChangeChestsToLootCases());
        event.registerServerCommand(new CommandReloadLootcase());
        event.registerServerCommand(new ResetTime());
        if (true) {
            event.registerServerCommand(new CommandSaveStructure());
            event.registerServerCommand(new CommandCheckLoot());
        }
        event.registerServerCommand(new CommandLootChance());
        event.registerServerCommand(new CommandSetDay());
        event.registerServerCommand(CommandWth.instance);
    }

    @Mod.EventHandler
    public void serverStopping(FMLServerStoppedEvent event) {
        WeatherHandler.instance.fogManagerMap.forEach((i, e) -> e.setStarted(false));
        WeatherHandler.instance.rainManagerMap.forEach((i, e) -> e.setStarted(false));
        SpecialGenerator.instance.cities.clear();
        DynamicEventsGenerator.instance.targets.clear();
    }

    @EventHandler
    public void postInit(FMLPostInitializationEvent event) throws InterruptedException {
        // THIS IS TIER S THREAD MANAGEMENT 10/10
        synchronized (CommonProxy.MONITOR) {
            if (!CommonProxy.structuresLoaded) {
                CommonProxy.MONITOR.wait();
            }
        }
        if (FMLLaunchHandler.side().isClient()) {
            Main.settingsZp = new SettingsZp(Minecraft.getMinecraft().mcDataDir);
        }
        Main.settingsZombieMiningZp = new SettingsZombieMiningZp(FMLLaunchHandler.side().isClient() ? Minecraft.getMinecraft().mcDataDir : new File("config"));
        Main.settingsZombieMiningZp.loadOptions();
        for (String text : nothingToSeeHere) {
            FMLLog.info(text);
        }
    }

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        System.err.println(t + " has unhandled exception:" + e);
    }

    public enum ModStatus {
        ALPHA(true, "a"),
        BETA(true, "b"),
        DEV(true, "dev"),
        DEMO(true, "dem"),
        UNSTABLE(true, "uns"),
        STABLE(false, "stb"),
        EXP(true, "exp");

        private final String ver;
        private final boolean displayUnstableWarning;

        ModStatus(boolean displayUnstableWarning, String ver) {
            this.displayUnstableWarning = displayUnstableWarning;
            this.ver = ver;
        }

        public boolean isDisplayUnstableWarning() {
            return this.displayUnstableWarning;
        }

        public String getVer() {
            return this.ver;
        }
    }
}