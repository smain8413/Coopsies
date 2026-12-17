package com.github.smain8413.cmsm.mixin.server.mixins.commands;

import com.github.smain8413.cmsm.commands.CoopsiesSetPermsCommand;
import com.github.smain8413.cmsm.commands.ResetCommand;
import com.github.smain8413.cmsm.commands.VoteResetCommand;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CommandManager.class)
public abstract class CommandManagerMixin {
    @Shadow
    @Final
    private CommandDispatcher<ServerCommandSource> dispatcher;

    @Inject(method = "<init>", at = @At(value = "TAIL"))
    private void onInit(CommandManager.RegistrationEnvironment environment, CallbackInfo ci) {
        VoteResetCommand.register(this.dispatcher);
        ResetCommand.register(this.dispatcher);
        CoopsiesSetPermsCommand.register(dispatcher);
    }
}
