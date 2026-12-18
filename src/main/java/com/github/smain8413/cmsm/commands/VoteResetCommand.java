package com.github.smain8413.cmsm.commands;

import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.network.MessageType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.LiteralText;

public class VoteResetCommand {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
                CommandManager.literal("coopsies:vote_to_reset")
                        .requires(source -> ResetCommand.hasPermissionLevel(source, ProgressData.ProgressDataHelper.ResetPermissions.PLAYER))
                        .executes(commandContext -> {
                            if (commandContext.getSource().getPlayer().notInAnyWorld) return -1;
                            ProgressData progressData = ((ServerExtras) commandContext.getSource().getMinecraftServer()).
                                    minecraftCoopMultiplayerSpeedrunMod$getProgressData();
//                            server.getPlayerManager().broadcastChatMessage(new LiteralText(commandContext.getSource().getName() + " voted to reset early.\nCurrent votes: " + (progressData.votesToFinish.size() + 1) + "/" + (
//                                    (int)(progressData.voteFinishEarlyPercentage * progressData.server.getCurrentPlayerCount()) + 1)), MessageType.CHAT, commandContext.getSource().getPlayer().getUuid());
                            progressData.addVoteToFinish(commandContext.getSource().getPlayer());
                            return 1;
                        })
        );

    }
}
