package com.github.smain8413.cmsm.worldgen;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.gen.ChunkRandom;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.SingleStateFeatureConfig;

import java.util.List;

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
        Feature.LAKE.generate(world, structureAccessor, chunkGenerator, random, centerPos, new SingleStateFeatureConfig(Blocks.LAVA.getDefaultState()));
    }

    private BlockPos getValidPosition() {
        BlockPos pos = getRandomPosition();
        BlockState topBlock = getBlockStateofTopBlock(pos);
        System.out.println(topBlock.getBlock());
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
        return randomPosOut.add(0, yPos, 0);
    }

    private int getValidYPos(BlockPos pos) {
        Chunk chunk = world.getChunk(pos.getX() >> 4, pos.getZ() >> 4, ChunkStatus.STRUCTURE_REFERENCES, true);
        int topY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ());
        if (topY == 0) {
            for(topY = world.getDimensionHeight(); topY >= 0; --topY) {
                BlockState state = world.getBlockState(new BlockPos(pos.getX(), topY, pos.getZ()));
                if (state.getMaterial().blocksMovement() && !(state.getBlock() instanceof LeavesBlock) && state.getMaterial() != Material.WOOD) {
                    break;
                }
                state = chunk.getBlockState(pos);
                if (state.getMaterial().blocksMovement() && !(state.getBlock() instanceof LeavesBlock) && state.getMaterial() != Material.WOOD) {
                    break;
                }
            }
        }
        return topY -1;
    }

    private BlockState getBlockStateofTopBlock(BlockPos pos) {
        BlockPos posAtTop = new BlockPos(pos.getX(), world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ()), pos.getZ());
        return world.getBlockState(posAtTop);
    }
}
