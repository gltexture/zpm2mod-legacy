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

package ru.BouH_.world.generator;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraftforge.event.world.WorldEvent;
import ru.BouH_.ConfigZp;
import ru.BouH_.Main;
import ru.BouH_.entity.projectile.EntityFlare2;
import ru.BouH_.entity.zombie.*;
import ru.BouH_.gameplay.WorldManager;
import ru.BouH_.network.NetworkHandler;
import ru.BouH_.network.packets.misc.sound.PacketSound;
import ru.BouH_.world.generator.cities.SpecialGenerator;
import ru.BouH_.world.generator.save.WorldSaveEvents;
import ru.BouH_.world.structures.base.AStructure;
import ru.BouH_.world.structures.base.StructureHolder;
import ru.BouH_.world.structures.building.HeliEventStructure;
import ru.BouH_.world.type.WorldTypeZp;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DynamicEventsGenerator extends AGenerator {
    public static DynamicEventsGenerator instance = new DynamicEventsGenerator();
    public List<Target> targets;
    private List<AStructure> heliCrash;

    protected DynamicEventsGenerator() {
        super(3);
        this.targets = new ArrayList<>();
    }

    @Override
    public void loadStructures() {
        StructureHolder dynamic_helicrash1 = StructureHolder.create("dynamic/dynamic_heli1");
        StructureHolder dynamic_helicrash2 = StructureHolder.create("dynamic/dynamic_heli2");
        StructureHolder dynamic_helicrash3 = StructureHolder.create("dynamic/dynamic_heli3");
        this.heliCrash = new ArrayList<AStructure>() {{
            add(new HeliEventStructure(dynamic_helicrash1, 1));
            add(new HeliEventStructure(dynamic_helicrash2, 1));
            add(new HeliEventStructure(dynamic_helicrash3, 1));
        }};
    }

    @SubscribeEvent
    public void onWorldLoad(WorldEvent.Load ev) {
        WorldSaveEvents.getStorage(ev.world);
    }

    @SubscribeEvent
    public void onWorldSave(WorldEvent.Save ev) {
        Objects.requireNonNull(WorldSaveEvents.getStorage(ev.world)).markDirty();
    }

    @SubscribeEvent
    public void onWorldTick(TickEvent.WorldTickEvent ev) {
        if (ConfigZp.dynamicEvents && SpecialGenerator.getTerType(ev.world) instanceof WorldTypeZp) {
            if (ev.phase == TickEvent.Phase.END) {
                if (WorldManager.instance.serverWorldTickTime == 0) {
                    int day = (int) (ev.world.getTotalWorldTime() / 24000);
                    if (day > 0) {
                        if (day % 3 == 0) {
                            //System.out.println(ev.world.getWorldTime() % 24000);
                            if (ev.world.getWorldTime() % 24000 == 3000) {
                                for (Object o : ev.world.playerEntities) {
                                    EntityPlayer entityPlayer = (EntityPlayer) o;
                                    if (Main.rand.nextFloat() <= 0.15f) {
                                        this.tryGenHeliCrash(entityPlayer, ev.world);
                                    }
                                }
                                this.targets.removeIf(Target::isGenerated);
                            }
                        }
                        if (day % 7 == 0) {
                            if (ev.world.getWorldTime() % 24000 == 3200) {
                                for (Object o : ev.world.playerEntities) {
                                    EntityPlayer entityPlayer = (EntityPlayer) o;
                                    this.tryGenAirDrop(entityPlayer, ev.world);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void tryGenAirDrop(EntityPlayer entityPlayer, World world) {
        int x = MathHelper.floor_double(entityPlayer.posX) + 64 - Main.rand.nextInt(33);
        int z = MathHelper.floor_double(entityPlayer.posZ) + 64 - Main.rand.nextInt(33);
        EntityPlayerMP entityPlayerMP = (EntityPlayerMP) entityPlayer;
        NetworkHandler.NETWORK.sendTo(new PacketSound(3), entityPlayerMP);
        EntityFlare2 flare2 = new EntityFlare2(world, x + 0.5f, 256, z + 0.5f);
        world.spawnEntityInWorld(flare2);
    }

    private void tryGenHeliCrash(EntityPlayer entityPlayer, World world) {
        /*
                for (Target target : this.targets) {
            if (target.getStructure() == this.heliCrash && target.isGenerated() && entityPlayer.getDistance(target.x, entityPlayer.posY, target.z) <= 400) {
                return;
            }
        }
         */
        Collections.shuffle(this.targets);
        Iterator<Target> iterator = this.targets.iterator();
        while (iterator.hasNext()) {
            Target target = iterator.next();
            if (!target.isGenerated()) {
                AStructure structure = this.heliCrash.get(target.getId());
                if (entityPlayer.getDistance(target.x, entityPlayer.posY, target.z) > 86 && entityPlayer.getDistance(target.x, entityPlayer.posY, target.z) <= 318) {
                    if (this.checkStructureRegion(world, target.getX(), target.getY(), target.getZ(), target.getX() + structure.getStructureHolder().getMaxX(), target.getY() + structure.getStructureHolder().getMaxY(), target.getZ() + structure.getStructureHolder().getMaxZ())) {
                        if (structure.runGenerator(world, target.getX(), target.getY(), target.getZ(), 0)) {
                            System.out.println(target.getX() + " " + target.getZ());
                            NetworkHandler.NETWORK.sendToAllAround(new PacketSound(0), new NetworkRegistry.TargetPoint(0, target.x, entityPlayer.posY, target.z, 324));
                            target.setGenerated(true);

                            {
                                int minX = target.getX();
                                int minZ = target.getZ();
                                int maxX = minX + structure.getStructureHolder().getMaxX();
                                int maxZ = minZ + structure.getStructureHolder().getMaxZ();
                                for (int i = 0; i < 6; i++) {
                                    AZombieBase zombie;
                                    if (i == 0) {
                                        zombie = new EntityZombieTank(world);
                                    } else {
                                        zombie = world.rand.nextFloat() < 0.75F ? new EntityZombieMilitary(world) : new EntityZombieCitizen(world);
                                    }
                                    int side = world.rand.nextInt(4);
                                    double x;
                                    double z;
                                    switch (side) {
                                        case 0:
                                            x = (minX + maxX + 1) / 2.0;
                                            z = minZ - 1;
                                            break;
                                        case 1:
                                            x = (minX + maxX + 1) / 2.0;
                                            z = maxZ + 1;
                                            break;
                                        case 2:
                                            x = minX - 1;
                                            z = (minZ + maxZ + 1) / 2.0;
                                            break;
                                        default:
                                            x = maxX + 1;
                                            z = (minZ + maxZ + 1) / 2.0;
                                            break;
                                    }
                                    zombie.setPosition(x + 0.5, target.getY() + 2, z + 0.5);
                                    zombie.onSpawnWithEgg(null);
                                    zombie.lockUnloadingTicks = 3600;
                                    world.spawnEntityInWorld(zombie);
                                }
                            }
                            break;
                        }
                    } else {
                        iterator.remove();
                    }
                }
            }
        }
    }

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        int x = chunkX * 16 + 8;
        int z = chunkZ * 16 + 8;
        int y = this.findY(world, x, z);

        List<Integer> list = IntStream.rangeClosed(0, this.heliCrash.size() - 1).boxed().collect(Collectors.toList());
        Collections.shuffle(list);
        for (int i : list) {
            AStructure aStructure = this.heliCrash.get(i);
            if (SpecialGenerator.getTerType(world) instanceof WorldTypeZp) {
                if (this.checkRegion(world, aStructure, x, y, z)) {
                    this.targets.add(new Target(i, x, y, z));
                    return;
                }
            }
        }
    }

    private boolean checkRegion(World world, AStructure aStructure, int x, int y, int z) {
        for (DynamicEventsGenerator.Target target : this.targets) {
            int deltaX = target.getX() - x;
            int deltaZ = target.getZ() - z;
            if (Math.sqrt(deltaX * deltaX + deltaZ * deltaZ) < 86) {
                return false;
            }
        }
        return this.checkStructureRegion(world, x, y, z, x + aStructure.getStructureHolder().getMaxX(), y + aStructure.getStructureHolder().getMaxY(), z + aStructure.getStructureHolder().getMaxZ());
    }

    private boolean checkStructureRegion(World world, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
        if (world.getBlock(minX, minY + 1, minZ).getMaterial().isLiquid()) {
            return false;
        }
        for (int i = minX; i <= maxX; i++) {
            for (int k = minY; k <= maxY; k++) {
                for (int j = minZ; j <= maxZ; j++) {
                    Block block = world.getBlock(i, k, j);
                    if (k == minY) {
                        if (!block.isOpaqueCube()) {
                            return false;
                        }
                    } else {
                        if (!block.getMaterial().isReplaceable() && !(block instanceof BlockBush)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    //-6295887901091295359
    private int findY(World world, int x, int z) {
        return world.getPrecipitationHeight(x, z) - 1;
    }

    public static class Target implements Serializable {
        private final int x;
        private final int y;
        private final int z;
        private final int id;
        private boolean isGenerated;

        public Target(int id, int x, int y, int z) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.isGenerated = false;
            this.id = id;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getZ() {
            return this.z;
        }

        public boolean isGenerated() {
            return this.isGenerated;
        }

        public void setGenerated(boolean generated) {
            this.isGenerated = generated;
        }

        public int getId() {
            return this.id;
        }
    }
}
