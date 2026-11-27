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

package ru.BouH_.hook.server.queue;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

import java.util.ArrayDeque;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;

// I MADE THIS, BECAUSE CITY GEN IS DUMB AND STUPID. TODO: FULL REMASTER
public final class WorldBlockQueue {
    private static final Map<World, WorldBlockQueue> QUEUES = new WeakHashMap<>();
    private final Queue<BlockTask> tasks = new ArrayDeque<>();
    private boolean generationActive;
    private boolean processing;
    private final Queue<Runnable> postDecorationTasks = new ArrayDeque<>();
    private boolean processingPostDecorations;

    private WorldBlockQueue() {
    }

    public static WorldBlockQueue get(World world) {
        synchronized (QUEUES) {
            WorldBlockQueue queue = QUEUES.get(world);
            if (queue == null) {
                queue = new WorldBlockQueue();
                QUEUES.put(world, queue);
            }
            return queue;
        }
    }

    public void beginGeneration() {
        generationActive = true;
    }

    public void endGeneration() {
        generationActive = false;
    }

    public boolean isGenerationActive() {
        return generationActive;
    }

    public boolean isProcessing() {
        return processing;
    }

    public void enqueue(int x, int y, int z, Block block, int meta, int flags) {
        this.tasks.add(new BlockTask(x, y, z, block, meta, flags));
    }

    public int process(World world, int maxBlocks) {
        if (processing || world.isRemote) {
            return 0;
        }
        processing = true;
        int processed = 0;
        try {
            while ((maxBlocks < 0 || processed < maxBlocks) && !this.tasks.isEmpty()) {
                BlockTask task = this.tasks.poll();
                if (task.y >= 0 && task.y < 256) {
                    world.setBlock(task.x, task.y, task.z, task.block, task.meta, task.flags);
                    movePlayersFromBlock(world, task.x, task.y, task.z);
                }
                processed++;
            }
        } finally {
            processing = false;
        }
        return processed;
    }

    public int size() {
        return this.tasks.size();
    }

    private void movePlayersFromBlock(World world, int x, int y, int z) {
        AxisAlignedBB blockBox = AxisAlignedBB.getBoundingBox(x, y, z, x + 1, y + 1, z + 1);
        for (Object object : world.playerEntities) {
            EntityPlayer player = (EntityPlayer) object;
            if (!player.boundingBox.intersectsWith(blockBox)) {
                continue;
            }
            for (int offset = 1; offset <= 128; offset++) {
                AxisAlignedBB movedBox = player.boundingBox.offset(0, offset, 0);
                if (world.getCollidingBoundingBoxes(player, movedBox).isEmpty()) {
                    player.setPosition(player.posX, player.posY + offset, player.posZ);
                    break;
                }
            }
        }
    }

    public void enqueuePostDecoration(Runnable task) {
        if (task != null) {
            postDecorationTasks.add(task);
        }
    }

    public void processPostDecorations(int maxTasks) {
        if (processingPostDecorations || maxTasks == 0) {
            return;
        }
        processingPostDecorations = true;
        int processed = 0;
        try {
            while ((maxTasks < 0 || processed < maxTasks) && !postDecorationTasks.isEmpty()) {
                Runnable task = postDecorationTasks.poll();
                if (task != null) {
                    task.run();
                }
                processed++;
            }
        } finally {
            processingPostDecorations = false;
        }
    }

    public void forceProcessPostDecorations() {
        processPostDecorations(-1);
    }

    public int getPostDecorationQueueSize() {
        return postDecorationTasks.size();
    }

    private static final class BlockTask {
        final int x;
        final int y;
        final int z;
        final Block block;
        final int meta;
        final int flags;

        BlockTask(int x, int y, int z, Block block, int meta, int flags) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.block = block;
            this.meta = meta;
            this.flags = flags;
        }
    }
}
