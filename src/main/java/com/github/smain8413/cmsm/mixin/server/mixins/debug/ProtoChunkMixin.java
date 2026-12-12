package com.github.smain8413.cmsm.mixin.server.mixins.debug;

import com.github.smain8413.cmsm.utils.interfaces.ChunkExtras;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.ProtoChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mixin(ProtoChunk.class)
public abstract class ProtoChunkMixin implements Chunk, ChunkExtras {

    @Shadow public abstract ChunkPos getPos();

    @Shadow @Final private ChunkPos pos;
    @Unique
    private static final List<Vec3i> ADJACENT = List.of(new Vec3i(-1, 0, 0), new Vec3i(1, 0, 0),
            new Vec3i(0, 0, 1), new Vec3i(0, 0, -1), new Vec3i(1, 0, -1),
            new Vec3i(1, 0, 1), new Vec3i(-1, 0, -1), new Vec3i(-1, 0, 1));

    @Unique
    Map<Runnable, ChunkStatus> statusQueue = new HashMap<>();

    @Unique
    Map<Runnable, ChunkPos> posQueue = new HashMap<>();

    @Unique
    ChunkRegion region;

    @Unique
    @Override
    public void coop_speedrun_mod_f$setRegion(ChunkRegion region) {
        this.region = region;
    }

    @Unique
    @Override
    public void coop_speedrun_mod_f$QueueForChunkStatus(Runnable onReachStatus, ChunkStatus status, ChunkPos initialPos) {
        if (this.getStatus().isAtLeast(status)) {
//            for (Vec3i chunkPosOffset: ADJACENT) {
//                Chunk adjacentChunk = region.getChunk(getPos().x + chunkPosOffset.getX(), getPos().z + chunkPosOffset.getZ(), status, false);
//                if (adjacentChunk == null) {
//                    adjacentChunk = region.getChunk(getPos().x + chunkPosOffset.getX(), getPos().z + chunkPosOffset.getZ(), ChunkStatus.EMPTY);
//                    if (adjacentChunk != null && adjacentChunk.getPos().getCenterBlockPos().isWithinDistance(initialPos.getCenterBlockPos(),31)) {
//                        ((ChunkExtras)adjacentChunk).coop_speedrun_mod_f$QueueForChunkStatus(onReachStatus, status, initialPos);
//                    }
//                }
//            }
//            try {
//                onReachStatus.run();
//            } catch (Exception ignored) {}
//            return;
            onReachStatus.run();
        }
        statusQueue.put(onReachStatus, status);
        posQueue.put(onReachStatus, initialPos);
    }

    @Inject(method = "setStatus", at = @At("TAIL"))
    public void onSetStatus(ChunkStatus status, CallbackInfo ci) {
        for (Runnable key: statusQueue.keySet()) {
//            if (!status.isAtLeast(statusQueue.get(key))) continue;
//            ChunkPos initialPos = posQueue.get(key);
////            if (this.getStatus().isAtLeast(status)) {
//            for (Vec3i chunkPosOffset: ADJACENT) {
//                Chunk adjacentChunk = region.getChunk(getPos().x + chunkPosOffset.getX(), getPos().z + chunkPosOffset.getZ(), status, false);
//                if (adjacentChunk == null) {
//                    adjacentChunk = region.getChunk(getPos().x + chunkPosOffset.getX(), getPos().z + chunkPosOffset.getZ(), ChunkStatus.EMPTY);
//                    if (adjacentChunk != null && adjacentChunk.getPos().getCenterBlockPos().isWithinDistance(initialPos.getCenterBlockPos(),31)) {
//                        ((ChunkExtras)adjacentChunk).coop_speedrun_mod_f$QueueForChunkStatus(key, status, initialPos);
//                    }
//                }
//            }
//            try {
//                System.out.println("running one onsetstatus");
//                key.run();
//            } catch (Exception ignored) {}
            key.run();
                statusQueue.remove(key);
                posQueue.remove(key);
//            return;
//            }

        }
    }


}
