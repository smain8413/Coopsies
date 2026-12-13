package com.github.smain8413.cmsm.worldgen;


import com.google.common.collect.Lists;
import net.minecraft.block.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.biome.Biomes;
import net.minecraft.world.gen.ChunkRandom;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.SingleStateFeatureConfig;

import java.util.*;

public class LavaLakeGenerator {

    private static final float MAX_FROM_CENTER = 300f;
    private static final float MAX_FROM_OTHER = 40f;

    private static final List<Direction> DIRECTIONS = List.of(Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST);
    private final int count;
    private final int range;
    private final long populationSeed;
    private final BlockPos origin;
    private final BlockPos originFlat;
    private List<Direction> localDirections = new ArrayList<>(4);
    private List<BlockPos> lakePositions = new ArrayList<>();

    public List<BlockPos> getLakePositions() {
        return lakePositions;
    }


    public LavaLakeGenerator(BlockPos startPos, int count, int range, long seed) {
        this.origin = startPos;
        this.originFlat = startPos.add(0, -startPos.getY(), 0);
        this.count = count;
        this.range = range;
        ChunkRandom random = new ChunkRandom();
        this.populationSeed = random.setPopulationSeed(seed, startPos.getX(), startPos.getZ());
        localDirections = Lists.newArrayList(DIRECTIONS);
        Collections.shuffle(localDirections);
    }

    public void generate(ServerWorldAccess worldAccess, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator) {
        BlockPos.Mutable posOffset = new BlockPos.Mutable(0, 0, 0);
        int originY = -1;

        while (lakePositions.size() < count && !localDirections.isEmpty()) {
            Direction direction = localDirections.get(0);
            ChunkRandom random = new ChunkRandom();
            random.setDecoratorSeed(populationSeed, DIRECTIONS.indexOf(direction), 10);
            int primaryDistance = range + 1; // maybe add a little variation??
            int offsetDistance = random.nextInt(range * 2) - range;

            posOffset.move(direction, primaryDistance)
                    .move(direction.rotateYClockwise(), offsetDistance);

            BlockPos offsetPos = posOffset.toImmutable();

            int checkRelE = 0, checkRelN = 0;
            Boolean[] posnegValid = new Boolean[]{true, true};

            while (true) {
                int posnegIdx = checkRelN > 0 ? 0 : 1;
                posOffset.set(offsetPos, origin.getX(), 0, origin.getZ())
                        .move(direction, checkRelN << 4)
                        .move(direction.rotateYClockwise(), checkRelE << 4);
                posnegValid[posnegIdx] = posnegValid[posnegIdx] && posOffset.isWithinDistance(originFlat, MAX_FROM_CENTER);

                boolean canGenerate = posnegValid[posnegIdx];
                for (BlockPos location : lakePositions) {
                    if (!canGenerate) break;
                    if (location.add(0, location.getY(), 0).isWithinDistance(posOffset, MAX_FROM_OTHER)) {
                        canGenerate = false;
                    }
                }

                if (canGenerate) {
//                    int highestPoolY = 0; // check in square or diagonal 14-15 blocks from pos
//                    int poolY = getValidY(worldAccess, posOffset.getX(), posOffset.getZ());
                    int poolY = worldAccess.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, posOffset.getX(), posOffset.getZ());
                    posOffset.setY(poolY);
                    if (originY < 0) {
                        originY = worldAccess.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, origin.getX(), origin.getZ());
                    }
                    // pool cant be in ocean, cant be 10 blocks above center (visibility), and max y should be within 6 blocks of y (also pool has to generate)
                    if (worldAccess.getBiome(posOffset).equals(Biomes.OCEAN)) {
                        posnegValid[posnegIdx] = false;
                    } else if (poolY - originY < 10 && Feature.LAKE.generate(worldAccess, structureAccessor, chunkGenerator, random, posOffset, new SingleStateFeatureConfig(Blocks.LAVA.getDefaultState()))) {
                        lakePositions.add(posOffset);
                    }
                }

                if (checkRelN > 0) {
                    if (checkRelN > 16) {
                        localDirections.remove(direction);
                        break;
                    }
                    checkRelN = -checkRelN;
                } else if (checkRelN < -4) {
                    if (checkRelE == 0) {
                        checkRelE = -1;
                    } else if (checkRelE == -1) {
                        checkRelE = 1;
                    } else {
                        checkRelN = Math.abs(checkRelN) + 1;
                    }
                } else {
                    checkRelN = Math.abs(checkRelN) + 1;
                }
            }


        }

    }

    public int getValidY(ServerWorldAccess world, int x, int z) {
        BlockPos checkPos = new BlockPos(x, world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x, z), z);
        int i;
        for (i = checkPos.getY(); i > 0; i--) {
            BlockState state = world.getBlockState(checkPos.down(i));
            if (state.getMaterial().equals(Material.WOOD) || state.getBlock() instanceof LeavesBlock || !state.getMaterial().blocksMovement())continue;
            break;
        }
        return i;
    }


}
