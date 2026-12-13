package com.github.smain8413.cmsm.mixin.server.mixins.debug;


import com.github.smain8413.cmsm.Cmsm;
import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.interfaces.ServerWorldExtras;
import com.github.smain8413.cmsm.worldgen.LavaLakeCreator;
import com.github.smain8413.cmsm.worldgen.LavaLakeGenerator;
import com.github.smain8413.cmsm.worldgen.LavaLakePositioner;
import net.minecraft.structure.*;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(DesertTempleGenerator.class)
public abstract class DesertPyramidMixin extends StructurePieceWithDimensions {
    protected DesertPyramidMixin(StructurePieceType type, Random random, int x, int y, int z, int width, int height, int depth) {
        super(type, random, x, y, z, width, height, depth);
    }

    @Inject(method = "generate", at = @At("RETURN"))
    protected void onGenerate(ServerWorldAccess serverWorldAccess, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox boundingBox, ChunkPos chunkPos, BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
        if (Math.abs(blockPos.getX()) < 500 && Math.abs(blockPos.getZ()) < 500) {
//            structureAccessor.addStructureReference();
            if (Cmsm.debug) {
//                BlockPos pos = new LavaLakeCreator().create(blockPos, serverWorldAccess, 40, 64, structureAccessor, chunkGenerator, boundingBox);

                System.out.println("Block: " + serverWorldAccess.getBlockState(
                        new BlockPos(blockPos.getX(), 64, blockPos.getZ())
                ));
//                new LavaLakePositioner(blockPos, serverWorldAccess, 40, chunkGenerator, structureAccessor).generate();
                // might need worldextras (hope not)
                ((ServerWorldExtras)serverWorldAccess.getWorld()).cmsm$addLavaLakeGenerator(new LavaLakeGenerator(blockPos, 4, 80, serverWorldAccess.getSeed()));
            }
        }
    }

}
