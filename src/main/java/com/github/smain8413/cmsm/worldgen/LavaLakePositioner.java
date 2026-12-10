package com.github.smain8413.cmsm.worldgen;

import com.github.smain8413.cmsm.Cmsm;
import com.github.smain8413.cmsm.utils.interfaces.ChunkExtras;
import com.github.smain8413.cmsm.utils.interfaces.ChunkGeneratorExtras;
import com.github.smain8413.cmsm.utils.interfaces.ServerWorldExtras;
import com.github.smain8413.cmsm.utils.object_oriented.QueuedAction;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.Material;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.BlockView;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.gen.ChunkRandom;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.SingleStateFeatureConfig;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.logging.Logger;

public class LavaLakePositioner {

    private static final List<Vec3i> DIRECTIONS = List.of(new Vec3i(1, 0, 0), new Vec3i(-1, 0, 0), new Vec3i(0, 0, 1), new Vec3i(0, 0, -1));
    private static ChunkRandom random;
    private final BlockPos centerPos;
    private final int structureRadius;
    private final int maxRadius;
    private final ChunkGenerator chunkGenerator;
    private final StructureAccessor structureAccessor;
    private final ServerWorldAccess world;


    public LavaLakePositioner(BlockPos pos, ServerWorldAccess world, int structureRadius, ChunkGenerator chunkGenerator, StructureAccessor structureAccessor) {
        if (random == null) random = new ChunkRandom(world.getSeed());
        this.structureRadius = structureRadius;
        this.centerPos = pos;
        this.chunkGenerator = chunkGenerator;
        this.structureAccessor = structureAccessor;
        this.maxRadius = 128;
        this.world = world;
    }

    public void generate() {
        BlockPos centerPos = getValidPosition();
        if (centerPos == null) {
            Cmsm.LOGGER.fatal("Lava lake couldn't be generated");
            return;
        }
//        chunkGenerator.generateFeatures((ChunkRegion) world, structureAccessor);
//        Set<Biome> biomesInArea = chunkGenerator.getBiomeSource().getBiomesInArea(centerPos.getX(), centerPos.getY(), centerPos.getZ(), 24);
//        ((ChunkGeneratorExtras)chunkGenerator).coop_speedrun_mod_f$QueueForGenerate(
//                () -> Feature.LAKE.generate(world, structureAccessor, chunkGenerator, random, centerPos, new SingleStateFeatureConfig(Blocks.LAVA.getDefaultState())),
//                (ChunkRegion) world, 16);
//        new ChunkRegion((ServerWorld) world, List.of())
        ((ChunkExtras) Objects.requireNonNull(world.getChunk(centerPos.getX() >> 4, centerPos.getZ() >> 4, ChunkStatus.EMPTY, true))).coop_speedrun_mod_f$QueueForChunkStatus(() -> {
            System.out.println("Lake generating at: " + centerPos);
            Feature.LAKE.generate(world, structureAccessor, chunkGenerator, random, centerPos, new SingleStateFeatureConfig(Blocks.LAVA.getDefaultState()));
        }, ChunkStatus.STRUCTURE_STARTS, 16);

    }

    private BlockPos getValidPosition() {
        BlockPos pos = getRandomPosition();
        if (pos == null || pos.getY() <= 0) return null;
        System.out.println(pos.getY() + " (~59)");
        BlockState topBlock = getBlockStateofTopBlock(pos);
        if (topBlock.getBlock().equals(Blocks.AIR)) return null;
//        System.out.println(topBlock.getBlock());
        BlockPos.Mutable checkPos = pos.mutableCopy();
        int directionIteration = 0;
        while (!topBlock.getMaterial().isSolid()) {
            Vec3i currentDirection = DIRECTIONS.get(directionIteration);
            checkPos.add(currentDirection);
            if (!checkPos.isWithinDistance(centerPos, maxRadius + structureRadius)) {
                checkPos.set(pos);
                if (++directionIteration >= DIRECTIONS.size()) {
                    throw new RuntimeException("error generating valid lava lake position within reasonable range of structure");
                }
            }
            topBlock = getBlockStateofTopBlock(checkPos);
        }
        return checkPos;
    }

    private BlockPos getRandomPosition() {
        int distance = random.nextInt(maxRadius);
        int offsetX = random.nextInt(distance*2) - distance;
        int offsetZ = (int)((random.nextInt(2) == 1 ? -1 : 1) * Math.sqrt(Math.pow(distance, 2) - Math.pow(offsetX, 2)));
        BlockPos randomPosOut = centerPos.add(offsetX + Math.copySign(structureRadius, offsetX), -centerPos.getY(), offsetZ + Math.copySign(structureRadius, offsetZ));
        int yPos = getValidYPos(randomPosOut);
        if (yPos <= 0) return null;
        return randomPosOut.add(0, yPos, 0);
    }

    private int getValidYPos(BlockPos pos) {
        int topY = 0;
        try {
            Chunk chunk = world.getChunk(pos.getX() >> 4, pos.getZ() >> 4, ChunkStatus.STRUCTURE_REFERENCES, true);
            topY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ());
            if (topY == 0) {
                for (topY = world.getDimensionHeight(); topY >= 0; --topY) {
                    BlockState state = world.getBlockState(new BlockPos(pos.getX(), topY, pos.getZ()));
                    if (state.getMaterial().blocksMovement() && !(state.getBlock() instanceof LeavesBlock) && state.getMaterial() != Material.WOOD) {
                        break;
                    }
//                state = chunk.getBlockState(pos);
//                if (state.getMaterial().blocksMovement() && !(state.getBlock() instanceof LeavesBlock) && state.getMaterial() != Material.WOOD) {
//                    break;
//                }
                }
            }
        } catch (Exception e) {
            Cmsm.LOGGER.fatal("chunk not in valid loaded state");
        }
        if(topY != 0)
            return topY -1;
        BlockView column = chunkGenerator.getColumnSample(
                pos.getX(),
                pos.getZ()
        );
        for (int y = chunkGenerator.getMaxY() - 1; y >= 0; --y) {
            BlockState state = column.getBlockState(
                    new BlockPos(pos.getX(), y, pos.getZ())
            );

            if (state.getMaterial().blocksMovement()
                    && !(state.getBlock() instanceof LeavesBlock)
                    && state.getMaterial() != Material.WOOD) {
                return y;
            }
        }

        return 0;
    }

    private BlockState getBlockStateofTopBlock(BlockPos pos) {
        try {
            BlockPos posAtTop = new BlockPos(pos.getX(), world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ()), pos.getZ());
            return world.getBlockState(posAtTop);
        } catch (RuntimeException ignored){
            BlockView column = chunkGenerator.getColumnSample(
                    pos.getX(),
                    pos.getZ()
            );
            for (int y = chunkGenerator.getMaxY() - 1; y >= 0; --y) {
                BlockState state = column.getBlockState(
                        new BlockPos(pos.getX(), y, pos.getZ())
                );

                if (state.getMaterial().blocksMovement()
                        && !(state.getBlock() instanceof LeavesBlock)
                        && state.getMaterial() != Material.WOOD) {
                    return state;
                }
            }
        }
        return Blocks.GRASS_BLOCK.getDefaultState();
    }
}
