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

package ru.BouH_.options.zm;

import cpw.mods.fml.common.FMLLog;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import ru.BouH_.network.NetworkHandler;
import ru.BouH_.network.packets.data.PacketClientSettings;
import ru.BouH_.options.SettingFloatBar;
import ru.BouH_.options.SettingObject;
import ru.BouH_.options.SettingTrueFalse;

import java.io.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SettingsZombieMiningZp {
    public File optionsFile;
    public static final Map<String, Integer> minigMap = new HashMap<>();

    public SettingsZombieMiningZp(File p_i1016_2_) {
        this.optionsFile = new File(p_i1016_2_, "optionsZmMiningZpm.txt");
    }

    public void loadOptions() {
        try {
            if (!this.optionsFile.exists()) {
                this.optionsFile.createNewFile();
                try (PrintWriter printwriter = new PrintWriter(new FileWriter(this.optionsFile))) {
                    printwriter.println("#tile.blockLapis=10");
                }
                return;
            }
            BufferedReader bufferedreader = new BufferedReader(new FileReader(this.optionsFile));
            String s;
            while ((s = bufferedreader.readLine()) != null) {
                String[] string = s.split("=");
                String txt = string[0];
                String value = string[1];
                if (txt.charAt(0) == '#') {
                    continue;
                }
                try {
                    SettingsZombieMiningZp.minigMap.put(txt, Integer.parseInt(value));
                } catch (Exception e) {
                    FMLLog.warning(e.getMessage());
                }
            }
            bufferedreader.close();
        } catch (Exception exception1) {
            FMLLog.info("Failed to load options", exception1);
        }
    }
}
