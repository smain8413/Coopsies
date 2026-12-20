package com.github.smain8413.cmsm.commands;

import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;

public class VoteResetCommand extends BaseCoopsiesCommand {
    public static final String commandString = "coopsies:vote_to_reset";

    public void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
                CommandManager.literal(commandString)
                        .requires(source -> hasPermissionLevel(source, ProgressData.ProgressDataHelper.ResetPermissions.PLAYER))
                        .executes(commandContext -> {
                            if (commandContext.getSource().getPlayer().notInAnyWorld) return -1;
                            ProgressData progressData = ((ServerExtras) commandContext.getSource().getMinecraftServer()).
                                    coopsies$getProgressData();
                            progressData.addVoteToFinish(commandContext.getSource().getPlayer());
                            return 1;
                        })
        );
    }
}
