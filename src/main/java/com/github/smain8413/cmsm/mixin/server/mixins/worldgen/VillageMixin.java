package com.github.smain8413.cmsm.mixin.server.mixins.worldgen;

import net.minecraft.structure.*;
import net.minecraft.world.gen.feature.FeatureConfig;
import org.spongepowered.asm.mixin.Mixin;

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
