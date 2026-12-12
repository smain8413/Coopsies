package com.github.smain8413.cmsm.worldgen;

import com.github.smain8413.cmsm.Cmsm;
import com.github.smain8413.cmsm.utils.interfaces.ChunkExtras;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.Material;
import net.minecraft.client.util.math.Vector4f;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.BlockView;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.gen.ChunkRandom;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.SingleStateFeatureConfig;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class LavaLakePositioner {

    private static final List<Vec3i> DIRECTIONS = List.of(new Vec3i(1, 0, 0), new Vec3i(-1, 0, 0), new Vec3i(0, 0, 1), new Vec3i(0, 0, -1));
    private static final Logger log = LogManager.getLogger(LavaLakePositioner.class);
    private static ChunkRandom random;
    private final BlockPos centerPos;
    private final int structureRadius;
    private final int maxRadius;
    private final ChunkGenerator chunkGenerator;
    private final StructureAccessor structureAccessor;
    private final ServerWorldAccess world;
    private static int generateCalls = 0;
    private static final int MAX_GENERATE_CALLS = 100;


    public LavaLakePositioner(BlockPos pos, ServerWorldAccess world, int structureRadius, ChunkGenerator chunkGenerator, StructureAccessor structureAccessor) {
        if (random == null) random = new ChunkRandom(world.getSeed());
        this.structureRadius = structureRadius;
        this.centerPos = pos;
        this.chunkGenerator = chunkGenerator;
        this.structureAccessor = structureAccessor;
        this.maxRadius = 84;
        this.world = world;
    }

    public void generate() {
        if (++generateCalls > MAX_GENERATE_CALLS) return;
        BlockPos centerPos = getValidPosition(); // not actually center pos ftr (I think)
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
        int chunkX = centerPos.getX() >>4;
        int chunkZ = centerPos.getZ() >> 4;
        log.info("gen@({},{})", centerPos.getX() >> 4, centerPos.getZ() >> 4);
//        System.out.println("Lake generating at: " + centerPos + "?");
        log.info("Lake generating at: {} {} {}", centerPos.getX(), centerPos.getY(), centerPos.getZ());
        System.out.println(((ChunkRegion)world).isChunkLoaded(chunkX, chunkZ));
//        System.out.println(world);
        try {
            ((ChunkExtras) ((ChunkRegion)world).getChunk(centerPos.getX() >> 4, centerPos.getZ() >> 4, ChunkStatus.EMPTY, true)).coop_speedrun_mod_f$QueueForChunkStatus(() -> {
                boolean generated = !Feature.LAKE.generate(world, structureAccessor, chunkGenerator, random, centerPos, new SingleStateFeatureConfig(Blocks.LAVA.getDefaultState()));
                System.out.println("Lake generated: " + generated);
//                Feature.LAKE.generate(world, structureAccessor, chunkGenerator, random, centerPos.down(2), new SingleStateFeatureConfig(Blocks.LAVA.getDefaultState()));
                if (!generated) generate(); // Questionable idea
            }, ChunkStatus.STRUCTURE_STARTS, new ChunkPos(centerPos));
        } catch (Exception e) {
//            Feature.LAKE.generate(world, structureAccessor, chunkGenerator, random, centerPos, new SingleStateFeatureConfig(Blocks.LAVA.getDefaultState()));
            Cmsm.LOGGER.fatal(Arrays.toString(e.getStackTrace()));
        }
    }

    private BlockPos getValidPosition() { //TODO next up ensure that LakeFeature.class:80 is going to be valid (check +15, (-4)+7(find real answer), +15)
        BlockPos pos = getRandomPosition(); // maybe there should be some kind of way to visualize this
        if (pos == null || pos.getY() <= 0) return null;
        System.out.println(pos.getY() + " (~91)");
        BlockState topBlock = getBlockStateofTopBlock(pos);
        if (topBlock.getBlock().equals(Blocks.AIR)) return null;
//        System.out.println(topBlock.getBlock());
        BlockPos.Mutable checkPos = pos.mutableCopy();
        int directionIteration = 0;
        while (!topBlock.getMaterial().isSolid()) {
            Vec3i currentDirection = DIRECTIONS.get(directionIteration);
            // this is horribly jank please do it properly
            Vec3i offset = currentDirection.getX() >= 0 && currentDirection.getZ() >=0 ?
                    currentDirection.offset(Direction.fromVector(currentDirection.getX(), currentDirection.getY(), currentDirection.getZ()), 15) : currentDirection;
            checkPos.add(offset);
            if (!checkPos.isWithinDistance(centerPos, maxRadius + structureRadius)) {
                checkPos.set(pos);
                if (++directionIteration >= DIRECTIONS.size()) {
                    throw new RuntimeException("error generating valid lava lake position within reasonable range of structure");
                }
            }
            topBlock = getBlockStateofTopBlock(checkPos);
            if (topBlock.getMaterial().isSolid()) {
                if (currentDirection.getX() <= 0 && currentDirection.getZ() <= 0) {
                    checkPos.add(-15, 0, -15);
                }
            }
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
            Cmsm.LOGGER.fatal("chunk not in valid loaded state, {} {}", pos.getX() >> 4, pos.getZ() >> 4);
        }
        if(topY != 0)
            return topY -1;
        BlockView column = chunkGenerator.getColumnSample(
                pos.getX(),
                pos.getZ()
        );

        for (int y = chunkGenerator.getMaxY() - 1; y >= 0; --y) {
            BlockState state = column.getBlockState(
                    new BlockPos(pos.getX(), y, pos.getZ()) // TODO optimize
            );

            if (state.getMaterial().blocksMovement()
                    && !(state.getBlock() instanceof LeavesBlock)) {
                return y;
            }
        }

        return 0;
    }

    private BlockState getBlockStateofTopBlock(BlockPos pos) {
        try {
            throw new RuntimeException("ignore");
//            BlockPos posAtTop = new BlockPos(pos.getX(),
////                    world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ())
//                    getValidYPos(pos),
//                    pos.getZ());
//            return world.getBlockState(posAtTop);
        } catch (RuntimeException ignored){
            BlockView column = chunkGenerator.getColumnSample(
                    pos.getX(),
                    pos.getZ()
            );
            int y = getValidYPos(pos);
            return column.getBlockState(new BlockPos(pos.getX(), y, pos.getZ()));

//            for (int y = chunkGenerator.getMaxY() - 1; y >= 0; --y) {
//                BlockState state = column.getBlockState(
//                        new BlockPos(pos.getX(), y, pos.getZ())
//                );
//
//                if (state.getMaterial().blocksMovement()
//                        && !(state.getBlock() instanceof LeavesBlock)) {
//                    return state;
//                }
//            }
        }
//        return Blocks.GRASS_BLOCK.getDefaultState();
    }
}
