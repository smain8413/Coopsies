package com.github.smain8413.cmsm.mixin.server.mixins.set_seed.with_seed;

import com.mojang.datafixers.util.Pair;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeSource;
import net.minecraft.world.biome.source.MultiNoiseBiomeSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;
import java.util.Optional;

import static net.minecraft.world.biome.source.MultiNoiseBiomeSource.*;

@Mixin(MultiNoiseBiomeSource.class)
public abstract class MultinoiseBiomeSourceMixin extends BiomeSource {
    @Final
    @Shadow
    private List<Pair<Biome.MixedNoisePoint, Biome>> biomePoints;
    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    @Final
    @Shadow
    private Optional<Preset> field_24721;

    protected MultinoiseBiomeSourceMixin(List<Biome> biomes) {
        super(biomes);
    }

    @Environment(EnvType.SERVER)
    public BiomeSource withSeed(long seed) {
        return new MultiNoiseBiomeSource(seed, this.biomePoints, this.field_24721);
    }
}
