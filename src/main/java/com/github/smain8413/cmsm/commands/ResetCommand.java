package com.github.smain8413.cmsm.commands;


import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.network.MessageType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.LiteralText;
import net.minecraft.util.Formatting;

import java.util.UUID;

@SuppressWarnings("SameReturnValue")
public class ResetCommand extends BaseCoopsiesCommand {

    @Override
    public void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
                        CommandManager.literal("coopsies:reset_world").requires(source->hasPermissionLevel(source, ProgressData.ProgressDataHelper.ResetPermissions.ADMIN))
                                .executes(commandContext -> resetAll(commandContext.getSource())));
    }

    protected static int resetAll(ServerCommandSource commandSource) {
        try {
            commandSource.getMinecraftServer().getPlayerManager().broadcastChatMessage(new LiteralText("Resetting World").formatted(Formatting.RED), MessageType.SYSTEM, commandSource.getPlayer().getUuid());
        } catch (CommandSyntaxException e) {
            commandSource.getMinecraftServer().getPlayerManager().broadcastChatMessage(new LiteralText("Resetting World").formatted(Formatting.RED), MessageType.SYSTEM, UUID.randomUUID());
        }
        ((ServerExtras)commandSource.getMinecraftServer()).coopsies$getProgressData().finish();
        return 1;
    }

}
