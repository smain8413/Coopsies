package com.github.smain8413.cmsm.utils.interfaces;

import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.chunk.ChunkStatus;
import org.spongepowered.asm.mixin.Unique;

public interface ChunkExtras {
    public void coop_speedrun_mod_f$QueueForChunkStatus(Runnable onReachStatus, ChunkStatus status);

    @Unique
    void coop_speedrun_mod_f$QueueForChunkStatus(Runnable onReachStatus, ChunkStatus status, ChunkPos radius);

    void coop_speedrun_mod_f$setRegion(ChunkRegion region);
}
