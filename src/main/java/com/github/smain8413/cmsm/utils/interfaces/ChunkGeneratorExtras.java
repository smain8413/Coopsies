package com.github.smain8413.cmsm.utils.interfaces;

import net.minecraft.world.ChunkRegion;
import net.minecraft.world.chunk.Chunk;
import org.spongepowered.asm.mixin.Unique;

public interface ChunkGeneratorExtras {

    @Unique
    void coop_speedrun_mod_f$QueueForGenerate(Runnable onGenerate, Chunk chunk, int blockRadius);

    @Unique
    void coop_speedrun_mod_f$QueueForGenerate(Runnable onGenerate, ChunkRegion chunk, int blockRadius);
}
