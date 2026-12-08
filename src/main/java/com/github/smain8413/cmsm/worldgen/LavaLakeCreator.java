package com.github.smain8413.cmsm.worldgen;


import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.Material;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.gen.ChunkRandom;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.SingleStateFeatureConfig;

public class LavaLakeCreator {
//    private static final List<Vec3i> DIRECTIONS = Lists.newArrayList(new Vec3i(1, 0, 0), new Vec3i(-1, 0, 0), new Vec3i(0, 0, 1), new Vec3i(0, 0, -1));
    private final ChunkRandom random = new ChunkRandom();

    protected static int getTopYNoTrees(BlockPos pos, ServerWorldAccess world) {
        int i;
        Chunk chunk = world.getChunk(pos.getX() >> 4, pos.getZ() >> 4, ChunkStatus.STRUCTURE_REFERENCES, true);
        System.out.printf("getting y for (chunk): %d, %d%n", pos.getX() >> 4, pos.getZ() >> 4);
        System.out.println(pos);
        System.out.println(chunk);
        for (i = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ()); i >= 0 ; --i) {
            assert chunk != null;
            BlockState state = chunk.getBlockState(new BlockPos(pos.getX(), i, pos.getZ()));
            if (state.getMaterial().blocksMovement() && !(state.getBlock() instanceof LeavesBlock) && state.getMaterial() != Material.WOOD) break;
        }
        return i;
    }
//    protected static int getTopYNoTrees(BlockPos pos, ServerWorldAccess world) {
//        int topY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ());
//        BlockPos.Mutable mutable = new BlockPos.Mutable(pos.getX(), topY, pos.getZ());
//
//        for (int y = topY; y >= 0; --y) {
//            mutable.setY(y);
//            BlockState state = world.getBlockState(mutable);
//            if (state.getMaterial().blocksMovement()
//                    && !(state.getBlock() instanceof LeavesBlock)
//                    && state.getMaterial() != Material.WOOD) {
//                return y;
//            }
//        }
//        return 0;
//    }

    protected static int getTopYNoTrees(BlockPos pos, ServerWorldAccess world, ChunkGenerator chunkGenerator) {
        int topY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ());

        // Fallback if the chunk's heightmap isn't generated yet
        if (topY <= 0) {
            return chunkGenerator.getHeightOnGround(pos.getX(), pos.getZ(), Heightmap.Type.MOTION_BLOCKING_NO_LEAVES);
        }

        BlockPos.Mutable mutable = new BlockPos.Mutable(pos.getX(), topY, pos.getZ());
        for (int y = topY; y >= 0; --y) {
            mutable.setY(y);
            BlockState state = world.getBlockState(mutable);
            if (state.getMaterial().blocksMovement()
                    && !(state.getBlock() instanceof LeavesBlock)
                    && state.getMaterial() != Material.WOOD) {
                return y;
            }
        }
        return topY;
    }

    @SuppressWarnings("UnusedReturnValue")
    public BlockPos create(BlockPos pos, ServerWorldAccess world, int structureRange, int maxRange, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, BlockBox box) {
//        new ChunkRegion((ServerWorld) world, List.of(world.getChunk(pos)));

        BlockPos lavaLakePos = getLavaLakePos(pos, world, structureRange, maxRange, chunkGenerator);
        buildLavaLake(lavaLakePos, world, structureAccessor, chunkGenerator);
        return lavaLakePos;
    }

    public BlockPos getLavaLakePos(BlockPos pos, ServerWorldAccess world, int structureRange, int maxRange, ChunkGenerator chunkGenerator) {
        random.setPopulationSeed(world.getSeed(), pos.getX(), pos.getZ());
        BlockPos out;
        int iterations = 0;
        int lakeRadius = random.nextInt(6) + 10;
        int nStructureRange = lakeRadius + structureRange;
        int nMaxRange = maxRange + lakeRadius - nStructureRange;
        do {
            BlockPos flatPos = pos.add(0, -1 * pos.getY(), 0);
            int xRand = random.nextInt(nMaxRange * 2) - maxRange;
            int xOffset = xRand < 0 ? xRand - nStructureRange : xRand + nStructureRange;
            int zRand = random.nextInt(maxRange * 2) - maxRange;
            int zOffset = (int) Math.signum(zRand) * nStructureRange + zRand;
            //TODO: implement checks to make sure it's valid
            flatPos = flatPos.add(xOffset, 0, zOffset);
            out = new BlockPos(flatPos.getX(), getTopYNoTrees(flatPos, world, chunkGenerator), flatPos.getZ());
            if (++iterations > 30) break;
        } while (out.getY() == 0);
        return out;
    }

//    public BlockPos getLavaLakePos(BlockPos pos, ServerWorldAccess world, int structureRange, int maxRange, ChunkGenerator chunkGenerator) {
//        random.setPopulationSeed(world.getSeed(), pos.getX(), pos.getZ());
//        int lakeRadius = random.nextInt(6) + 10;
//
//        int minOffset = structureRange + lakeRadius;
//        int spread = Math.max(1, maxRange - structureRange);
//
//        int xRand = random.nextInt(spread * 2) - spread;
//        int xOffset = xRand < 0 ? xRand - minOffset : xRand + minOffset;
//
//        int zRand = random.nextInt(spread * 2) - spread;
//        int zOffset = zRand < 0 ? zRand - minOffset : zRand + minOffset;
//
//        BlockPos target = new BlockPos(pos.getX() + xOffset, 0, pos.getZ() + zOffset);
//        return new BlockPos(target.getX(), getTopYNoTrees(target, world), target.getZ());
//    }

    public void buildLavaLake(BlockPos blockPos, ServerWorldAccess serverWorldAccess, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator) {
        Chunk chunk = serverWorldAccess.getChunk(blockPos.getX() >> 4, blockPos.getZ() >> 4, ChunkStatus.BIOMES, true);
        blockPos = blockPos.add(0, -6, 0);
        Feature.LAKE.generate(serverWorldAccess, structureAccessor, chunkGenerator, random, blockPos, new SingleStateFeatureConfig(Blocks.LAVA.getDefaultState()));
        System.out.printf("lava lake generated: %d, %d, %d %n", blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }


}
