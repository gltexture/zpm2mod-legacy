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

package com.bloodnbonesgaming.blockphysics;

import com.bloodnbonesgaming.blockphysics.util.BlockDef;
import com.bloodnbonesgaming.blockphysics.util.DefinitionMaps;
import com.bloodnbonesgaming.blockphysics.util.MoveDef;
import ru.BouH_.Main;

public final class ModBlockPhysicsCompat {
    private static final int META_COUNT = 16;

    private ModBlockPhysicsCompat() {}

    public static void register() {
        registerMoving("debris", true, "debris", "loose", 1, 35, 0, 0, 1500, 500);
        registerMoving("frozen_dirt", true, "frozen_dirt", "soil", 1, 35, 0, 1, 1500, 4000);
        registerMoving("gravel_layer", "gravel_layer", "loose", 2, 45, 0, 0, 1200, 500);
        registerMoving("sand_layer", "sand_layer", "loose", 2, 55, 0, 0, 1000, 300);
        registerMoving("sandbag", "sandbag", "soil", 1, 10, 0, 1, 1700, 3000);
        registerMoving("scrap", "scrap", "heavy", 1, 30, 0, 1, 2500, 12000);

        registerMoving("workbench_destroyed", "workbench_destroyed", "soil", 1, 30, 1, 0, 1500, 1800);
        registerMoving("furnace_destroyed", "furnace_destroyed", "heavy", 1, 30, 1, 1, 2500, 5000);
        registerMoving("empty_bookshelf", "empty_bookshelf", "soil", 1, 30, 1, 0, 1500, 2000);

        registerMoving("wooden_stakes", "wooden_stakes", "soil", 1, 10, 1, 0, 1500, 2500);
        registerMoving("wooden_stakes_stage2", "wooden_stakes_stage2", "loose", 1, 10, 1, 0, 1200, 1200);

        registerMoving("scrap_stakes", "scrap_stakes", "soil", 1, 10, 1, 0, 1500, 3500);
        registerMoving("scrap_stakes_stage2", "scrap_stakes_stage2", "loose", 1, 10, 1, 0, 1200, 1800);

        registerMoving("steel_stakes", "steel_stakes", "soil", 1, 10, 1, 0, 1800, 6000);
        registerMoving("steel_stakes_stage2", "steel_stakes_stage2", "loose", 1, 10, 1, 0, 1500, 3000);

        registerMoving("fortified_cobble", "fortified_cobble", "fortified_cobble", 1, 50, 1, 1, 2500, 12000);
        registerMoving("fortified_scrap_wood", "fortified_scrap_wood", "fortified_scrap_wood", 1, 45, 1, 1, 2500, 24000);
        registerMoving("fortified_iron_wood", "fortified_iron_wood", "fortified_iron_wood", 1, 30, 1, 1, 2500, 46000);
        registerMoving("fortified_steel_cobble", "fortified_steel_cobble", "fortified_steel_cobble", 1, 20, 1, 1, 3500, 64000);

        registerMoving("copper_ore", "copper_ore", "heavy", 1, 0, 1, 1, 2500, 16000);
        registerMoving("copper_block", "copper_block", "heavy", 1, 0, 1, 1, 6000, 32000);
        registerMoving("titan_ore", "titan_ore", "heavy", 1, 0, 1, 1, 2500, 40000);
        //registerMoving("titan", "titan", "heavy", 1, 0, 1, 1, 6000, 64000);

        registerMoving("armor", "armor", "armor_structure", 1, 0, 1, 1, 2500, 32000);
        registerMoving("armor2", "armor2", "armor_structure", 1, 0, 1, 1, 2500, 32000);
        registerMoving("armored_glass", "armored_glass", "armor_structure", 1, 0, 1, 1, 1500, 16000);

        registerMoving("road", "road", "heavy", 1, 30, 1, 1, 2500, 12000);
        registerMoving("roadSlab", "roadSlab", "heavy", 1, 30, 1, 1, 1250, 8000);
        registerMoving("road2", "road2", "heavy", 1, 30, 1, 1, 2500, 10000);
        registerMoving("road2Slab", "road2Slab", "heavy", 1, 30, 1, 1, 1250, 6000);

        registerMoving("concrete", "concrete", "concrete_structure", 1, 15, 1, 1, 2500, 64000);
        registerMoving("concrete2", "concrete2", "concrete_structure", 1, 15, 1, 1, 2500, 64000);
        registerMoving("concrete_green", "concrete_green", "concrete_structure", 1, 15, 1, 1, 2500, 64000);
        registerMoving("concreteStairs", "concreteStairs", "concrete_structure", 1, 15, 1, 1, 2000, 32000);
        registerMoving("concrete_f", "concrete_f", "concrete_structure", 1, 15, 1, 1, 2000, 32000);

        registerMoving("cone", "cone", "soil", 1, 0, 1, 0, 500, 500);
        registerMoving("pumpkinNew", "pumpkinNew", "soil", 1, 0, 1, 0, 1000, 1500);

        registerMoving("block_lamp", "block_lamp", "lamp", 1, 0, 1, 0, 1500, 2500);
        registerMoving("block_lamp_off", "block_lamp_off", "lamp", 1, 0, 1, 0, 1200, 1800);

        registerMoving("fireStone", "fireStone", "heavy", 1, 0, 1, 1, 2500, 12000);

        registerMoving("wire", true, "wire", "wire", 1, 0, 1, 0, 500, 1000);
        registerMoving("wire_stage2", true, "wire_stage2", "wire", 1, 0, 1, 0, 400, 800);
        registerMoving("wire_reinforced", true, "wire_reinforced", "wire", 1, 0, 1, 1, 1800, 8000);

        registerMoving("uranium", "uranium", "heavy", 1, 90, 0, 1, 6000, 32000);

        registerStatic(
                "lab",
                "mine",
                "wire3",
                "torch1",
                "torch2",
                "torch3",
                "torch4",
                "torch5",
                "lamp",
                "lamp_off",
                "concrete3",
                "concrete_f2",
                "radiation1",
                "radiation2",
                "gas",
                "acidCloud",
                "virus",
                "hunger",
                "barrier",
                "living_barrier",
                "movement_barrier",
                "pancirBlock",
                "c300Block",
                "kalibrBlock",
                "portalZp",
                "titan"

        );
    }

    private static void registerMoving(
            String blockName,
            String definitionName,
            String moveDefinition,
            int moveChanger,
            int slideChance,
            int fragile,
            int supportingBlock,
            int mass,
            int strength
    ) {
        registerMoving(blockName, false, definitionName, moveDefinition, moveChanger, slideChance, fragile, supportingBlock, mass, strength);
    }

    private static void registerMoving(
            String blockName,
            boolean trap,
            String definitionName,
            String moveDefinition,
            int moveChanger,
            int slideChance,
            int fragile,
            int supportingBlock,
            int mass,
            int strength
    ) {
        final BlockDef definition = new BlockDef(
                definitionName,
                moveDefinition,
                "default",
                1,
                0,
                moveChanger,
                supportingBlock,
                fragile,
                trap,
                1,
                false,
                5,
                0,
                mass,
                strength
        );

        DefinitionMaps.putBlockDef(definitionName, definition);
        registerBlockMapping(blockName, definitionName);
    }

    private static void registerStatic(String... blockNames) {
        for (String blockName : blockNames) {
            final String definitionName = "static_" + blockName;
            DefinitionMaps.putBlockDef(definitionName, new BlockDef(definitionName));
            registerBlockMapping(blockName, definitionName);
        }
    }

    private static void registerBlockMapping(String blockName, String definitionName) {
        final String[] metadataDefinitions = new String[META_COUNT];
        for (int meta = 0; meta < META_COUNT; meta++) {
            metadataDefinitions[meta] = definitionName;
        }
        DefinitionMaps.putBlockToBlockDef(Main.MODID + ":" + blockName, metadataDefinitions);
    }
}
