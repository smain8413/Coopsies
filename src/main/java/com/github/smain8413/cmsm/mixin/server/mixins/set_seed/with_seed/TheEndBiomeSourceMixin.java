package com.github.smain8413.cmsm.mixin.server.mixins.set_seed.with_seed;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeSource;
import net.minecraft.world.biome.source.TheEndBiomeSource;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

@Mixin(TheEndBiomeSource.class)
public abstract class TheEndBiomeSourceMixin extends BiomeSource {
    protected TheEndBiomeSourceMixin(List<Biome> biomes) {
        super(biomes);
    }
    @Environment(EnvType.SERVER)
    public BiomeSource withSeed(long seed) {
        return new TheEndBiomeSource(seed);
    }

}
