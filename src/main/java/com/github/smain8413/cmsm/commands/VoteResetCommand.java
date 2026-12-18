package com.github.smain8413.cmsm.commands;

import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;

import static com.github.smain8413.cmsm.commands.ResetCommand.hasPermissionLevel;

public class VoteResetCommand {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
                CommandManager.literal("coopsies:vote_to_reset")
                        .requires(source -> ResetCommand.hasPermissionLevel(source, ProgressData.ProgressDataHelper.ResetPermissions.PLAYER))
                        .executes(commandContext -> {
                            ((ServerExtras) commandContext.getSource().getMinecraftServer()).
                                    minecraftCoopMultiplayerSpeedrunMod$getProgressData().addVoteToFinish(commandContext.getSource().getPlayer());
                            return 1;
                        })
        );

    }
}
