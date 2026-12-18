package com.github.smain8413.cmsm.mixin.server.mixins.worldgen;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.ChunkRandom;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Biome.class)
public class BiomeMixin {

        @Inject(
                method = {"generateFeatureStep"},
                at = {@At(
                        value = "INVOKE",
                        target = "Ljava/util/stream/Stream;forEach(Ljava/util/function/Consumer;)V",
                        shift = At.Shift.AFTER
                )}
        )
    protected void onGenerateFeature(GenerationStep.Feature step, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, ServerWorldAccess serverWorldAccess, long populationSeed, ChunkRandom chunkRandom, BlockPos pos, CallbackInfo ci) {

        }
}
