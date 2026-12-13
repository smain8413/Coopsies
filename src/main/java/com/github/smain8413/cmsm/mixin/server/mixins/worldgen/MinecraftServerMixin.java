package com.github.smain8413.cmsm.mixin.server.mixins.worldgen;


import com.github.smain8413.cmsm.utils.interfaces.ServerWorldExtras;
import com.github.smain8413.cmsm.worldgen.LavaLakeGenerator;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.datafixers.DataFixer;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.resource.ServerResourceManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.WorldGenerationProgressListenerFactory;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.UserCache;
import net.minecraft.util.registry.RegistryTracker;
import net.minecraft.world.SaveProperties;
import net.minecraft.world.level.storage.LevelStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.net.Proxy;
import java.util.Iterator;

@Mixin({IntegratedServer.class, MinecraftDedicatedServer.class})
public abstract class MinecraftServerMixin extends MinecraftServer implements DedicatedServer {

    public MinecraftServerMixin(Thread thread, RegistryTracker.Modifiable modifiable, LevelStorage.Session session, SaveProperties saveProperties, ResourcePackManager<ResourcePackProfile> resourcePackManager, Proxy proxy, DataFixer dataFixer, ServerResourceManager serverResourceManager, MinecraftSessionService minecraftSessionService, GameProfileRepository gameProfileRepository, UserCache userCache, WorldGenerationProgressListenerFactory worldGenerationProgressListenerFactory) {
        super(thread, modifiable, session, saveProperties, resourcePackManager, proxy, dataFixer, serverResourceManager, minecraftSessionService, gameProfileRepository, userCache, worldGenerationProgressListenerFactory);
    }

    @SuppressWarnings("WhileLoopReplaceableByForEach")
    @Inject(method = "setupServer", at = @At("RETURN"))
    void onSetupFinish(CallbackInfoReturnable<Boolean> cir) {
        Iterator<ServerWorld> worldIterator = getWorlds().iterator(); //TODO qualify only if lava lakes decided to generate
        while (worldIterator.hasNext()) {
            ServerWorld world = worldIterator.next();
            Iterator<LavaLakeGenerator> generators = ((ServerWorldExtras)world).cmsm$getLavaLakeGenerators().iterator();
            while (generators.hasNext()) {
                LavaLakeGenerator generator = generators.next();
                generator.generate(world, world.getStructureAccessor(), world.getChunkManager().getChunkGenerator());
                System.out.println(generator.getLakePositions());
            }
        }

    }

}
