package com.github.smain8413.cmsm.mixin.server.mixins.debug;

import com.github.smain8413.cmsm.utils.interfaces.ChunkGeneratorExtras;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.Map;

@Mixin(ChunkGenerator.class)
public abstract class ChunkGeneratorMixin implements ChunkGeneratorExtras {

    @Unique
    Map<Runnable, ChunkRegion> runOnGenerate = new HashMap<>();

    @Unique
    @Environment(EnvType.SERVER)
    public abstract ChunkGenerator withSeed(long seed);

    @Inject(method = "generateFeatures", at = @At("TAIL"))
    public void onGenerateFeatures(ChunkRegion region, StructureAccessor accessor, CallbackInfo ci) {
        for (Runnable key: runOnGenerate.keySet()) {
            if (!runOnGenerate.get(key).equals(region)) continue;
            // might be better ways (net.minecraft.world.chunk.ProtoChunk#setStatus)
            key.run();
        }
    }

    @Unique
    @Override
    public void coop_speedrun_mod_f$QueueForGenerate(Runnable onGenerate, ChunkRegion chunkRegion, int blockRadius) {
        runOnGenerate.put(onGenerate, chunkRegion);
    }

}
