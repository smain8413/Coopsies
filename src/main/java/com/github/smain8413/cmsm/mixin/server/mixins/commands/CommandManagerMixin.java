package com.github.smain8413.cmsm.mixin.server.mixins.commands;

import com.github.smain8413.cmsm.commands.*;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(CommandManager.class)
public abstract class CommandManagerMixin {
    @Shadow
    @Final
    private CommandDispatcher<ServerCommandSource> dispatcher;

    @Unique
    private static final List<BaseCoopsiesCommand> COMMANDS = List.of(
            new ResetCommand(), new VoteResetCommand(), new CoopsiesSetPermsCommand(), new MaxLobbySizeCommand()
    );

    @Inject(method = "<init>", at = @At(value = "TAIL"))
    private void onInit(CommandManager.RegistrationEnvironment environment, CallbackInfo ci) {
        for (BaseCoopsiesCommand command : COMMANDS) {
            command.register(dispatcher);
        }
    }
}
