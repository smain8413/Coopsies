package com.github.smain8413.cmsm.mixin.server.mixins.debug;

import com.github.smain8413.cmsm.utils.interfaces.ChunkExtras;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.ProtoChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.Map;

@Mixin(ProtoChunk.class)
public abstract class ProtoChunkMixin implements Chunk, ChunkExtras {

    @Unique
    Map<Runnable, ChunkStatus> statusQueue = new HashMap<>();

    @Unique
    @Override
    public void coop_speedrun_mod_f$QueueForChunkStatus(Runnable onReachStatus, ChunkStatus status, int radius) {
        if (this.getStatus().isAtLeast(status)) {
            onReachStatus.run();
            return;
        }
        statusQueue.put(onReachStatus, status);
    }

    @Inject(method = "setStatus", at = @At("TAIL"))
    public void onSetStatus(ChunkStatus status, CallbackInfo ci) {
        for (Runnable key: statusQueue.keySet()) {
            if (!status.isAtLeast(statusQueue.get(key))) continue;
            key.run();
        }
    }


}
