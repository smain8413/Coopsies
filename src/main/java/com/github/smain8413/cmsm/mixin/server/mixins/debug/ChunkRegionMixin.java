package com.github.smain8413.cmsm.mixin.server.mixins.debug;

import com.github.smain8413.cmsm.Cmsm;
import net.minecraft.util.Util;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.awt.*;
import java.util.List;

@Mixin(ChunkRegion.class)
public abstract class ChunkRegionMixin implements ServerWorldAccess {
    @Final
    @Shadow
    private ChunkPos lowerCorner;
    @Final
    @Shadow
    private ChunkPos upperCorner;
    @Shadow
    @Final
    private List<Chunk> chunks;
    @Shadow
    @Final
    private int width;

    @Inject(method = "getChunk(IILnet/minecraft/world/chunk/ChunkStatus;Z)Lnet/minecraft/world/chunk/Chunk;", at = @At("HEAD"), cancellable = true)
    public void onGetChunk(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create, CallbackInfoReturnable<Chunk> cir) {
        if (!Cmsm.debug) return;
        if (isChunkLoaded(chunkX, chunkZ) || !create) return;
        Chunk chunk;
        System.out.printf("chunk(%s, %s) lowerCorner(%s, %s) upperCorner(%s, %s)%n", chunkX, chunkZ, lowerCorner.x, lowerCorner.z, upperCorner.x, upperCorner.z);
        System.out.printf("bools: lcx %s, lcz %s, ucx %s, ucz %s%n", chunkX > lowerCorner.x,chunkX < upperCorner.x, chunkZ > lowerCorner.z, chunkZ < upperCorner.z);
        if (chunkX > lowerCorner.x && chunkX < upperCorner.x && chunkZ > lowerCorner.z && chunkZ < upperCorner.z) {
            System.out.println("running??");
            int i = chunkX - lowerCorner.x;
            int j = chunkZ - lowerCorner.z;
            chunk = (Chunk)chunks.get(i + j * this.width);
            if (chunk.getStatus().isAtLeast(leastStatus)) {
//                return chunk;
                cir.setReturnValue(chunk);
            }
        }
        cir.cancel();
    }

//    @Inject(method = "") //todo? add region to chunks in chunk list
}
