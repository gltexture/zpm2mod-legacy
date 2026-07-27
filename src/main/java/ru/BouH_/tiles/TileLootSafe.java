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

package ru.BouH_.tiles;

import net.minecraft.nbt.NBTTagCompound;
import ru.BouH_.blocks.lootCases.EnumLootGroups;
import ru.BouH_.init.ItemsZp;
import ru.BouH_.tiles.loot_spawn.ItemToSpawn;
import ru.BouH_.tiles.loot_spawn.LootSpawnManager;

import java.util.HashSet;
import java.util.Set;

public class TileLootSafe extends TileLootCase {
    private static final Set<ItemToSpawn> lootList = new HashSet<>();
    public static LootSpawnManager lootSpawnManager = new LootSpawnManager(lootList);

    static {
        lootList.add(new ItemToSpawn(ItemsZp.book_miner, 1, 16));
        lootList.add(new ItemToSpawn(ItemsZp.book_gunsmith, 1, 16));
        lootList.add(new ItemToSpawn(ItemsZp.book_hunter, 1, 16));
        lootList.add(new ItemToSpawn(ItemsZp.book_farmer, 1, 16));
        lootList.add(new ItemToSpawn(ItemsZp.book_fisher, 1, 16));
        lootList.add(new ItemToSpawn(ItemsZp.book_survivor, 1, 16));

        lootList.add(new ItemToSpawn(ItemsZp.chemicals2, 1.0f, 1.0f, 1.0f, 5));
    }

    private boolean isClosed;

    public TileLootSafe() {
        this.isClosed = true;
    }

    public TileLootSafe(EnumLootGroups enumLootGroups, boolean addTrash, int type) {
        this(enumLootGroups, 1.0f, addTrash, type);
    }

    public TileLootSafe(EnumLootGroups enumLootGroups, float spawnLootChance, boolean addTrash, int type) {
        super(enumLootGroups, spawnLootChance, addTrash, type);
        this.isClosed = true;
    }

    public void checkForAdjacentChests() {
    }

    @Override
    protected void onOpen() {
    }

    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.isClosed = tag.getBoolean("isClosed");
    }

    public void writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.setBoolean("isClosed", this.isClosed);
    }

    public boolean isClosed() {
        return this.isClosed;
    }

    public void setClosed(boolean closed) {
        this.isClosed = closed;
    }
}
