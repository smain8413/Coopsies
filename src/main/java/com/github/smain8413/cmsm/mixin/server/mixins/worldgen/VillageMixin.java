package com.github.smain8413.cmsm.mixin.server.mixins.worldgen;

import com.github.smain8413.cmsm.utils.interfaces.ServerWorldExtras;
import com.github.smain8413.cmsm.worldgen.LavaLakeGenerator;
import net.minecraft.structure.*;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.FeatureConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(StructureStart.class)
public abstract class VillageMixin<C extends FeatureConfig> {

//    @Inject(method = "generateStructure", at = @At("RETURN"))
//    protected void onGenerate(ServerWorldAccess serverWorldAccess, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox blockBox, ChunkPos chunkPos, CallbackInfo ci) {
//        //noinspection ConstantValue
//        if (!((Object)this instanceof VillageStructureStart))return;
//        BlockPos blockPos = chunkPos.getCenterBlockPos();
//        if (Math.abs(blockPos.getX()) < 500 && Math.abs(blockPos.getZ()) < 500) {
//            ((ServerWorldExtras)serverWorldAccess.getWorld()).cmsm$addLavaLakeGenerator(new LavaLakeGenerator(blockPos, 2, 80, serverWorldAccess.getSeed()));
//        }
//    }
}
