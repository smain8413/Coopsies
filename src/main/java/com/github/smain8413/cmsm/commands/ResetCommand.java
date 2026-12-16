package com.github.smain8413.cmsm.commands;


import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.LiteralText;

public class ResetCommand {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
                        CommandManager.literal("reset_world").requires((serverCommandSource) -> serverCommandSource.hasPermissionLevel(3))
                                .executes(commandContext -> resetAll(commandContext.getSource())));
    }

    protected static int resetAll(ServerCommandSource commandSource) {
        ((ServerExtras)commandSource.getMinecraftServer()).minecraftCoopMultiplayerSpeedrunMod$getProgressData().finish();
        return 1;
    }

    protected static boolean hasCoopsiesPerms(ServerCommandSource serverCommandSource) {
        try {
            return ((ServerExtras)serverCommandSource.getMinecraftServer()).minecraftCoopMultiplayerSpeedrunMod$getProgressData().getPlayerPermissions(serverCommandSource.getPlayer()).compareTo(ProgressData.ProgressDataHelper.ResetPermissions.ADMIN) >= 0;
        } catch (CommandSyntaxException e) {
            serverCommandSource.sendError(new LiteralText(e.getMessage()));
            return serverCommandSource.hasPermissionLevel(3);
        }
    }
}
