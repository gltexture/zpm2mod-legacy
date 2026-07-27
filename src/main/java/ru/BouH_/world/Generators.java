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

package ru.BouH_.world;

import cpw.mods.fml.common.registry.GameRegistry;
import ru.BouH_.world.generator.AGenerator;

import java.util.HashSet;
import java.util.Set;

public class Generators {
    public final Set<AGenerator> generators;

    public Generators() {
        this.generators = new HashSet<>();
    }

    public void init(AGenerator aGenerator) {
        this.generators.add(aGenerator);
        GameRegistry.registerWorldGenerator(aGenerator, aGenerator.getGenId());
    }

    public void loadFiles() {
        for (AGenerator aGenerator : this.generators) {
            aGenerator.loadStructures();
        }
    }
}
