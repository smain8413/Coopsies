package com.github.smain8413.cmsm.commands;


import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.LiteralText;

public class ResetCommand {


    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
                        CommandManager.literal("coopsies:reset_world").requires(source->hasPermissionLevel(source, ProgressData.ProgressDataHelper.ResetPermissions.ADMIN))
                                .executes(commandContext -> resetAll(commandContext.getSource())));
    }

    protected static int resetAll(ServerCommandSource commandSource) {
        ((ServerExtras)commandSource.getMinecraftServer()).minecraftCoopMultiplayerSpeedrunMod$getProgressData().finish();
        return 1;
    }

//    protected static boolean hasCoopsiesAdmin(ServerCommandSource serverCommandSource) {
//        try {
//            return ((ServerExtras)serverCommandSource.getMinecraftServer()).minecraftCoopMultiplayerSpeedrunMod$getProgressData().getPlayerPermissions(serverCommandSource.getPlayer()).compareTo(ProgressData.ProgressDataHelper.ResetPermissions.ADMIN) >= 0;
//        } catch (CommandSyntaxException e) {
//            serverCommandSource.sendError(new LiteralText(e.getMessage()));
//            e.printStackTrace();
//            return serverCommandSource.hasPermissionLevel(3);
//        }
//    }

    protected static boolean hasPermissionLevel(ServerCommandSource source, ProgressData.ProgressDataHelper.ResetPermissions permissionLevel) {
//        System.out.println("hi");
        ProgressData progressData = ((ServerExtras)source.getMinecraftServer()).minecraftCoopMultiplayerSpeedrunMod$getProgressData();
        boolean valid = false;
        try {
//            System.out.println("player permission level " + progressData.getPlayerPermissions(source.getPlayer()));
//            System.out.println("Permission level vs " + permissionLevel.name() + ": " + progressData.getPlayerPermissions(source.getPlayer()).compareTo(permissionLevel));
            valid = progressData.getPlayerPermissions(source.getPlayer()).compareTo(permissionLevel) >= 0;
        } catch (CommandSyntaxException e) {
            e.printStackTrace();
            valid = source.hasPermissionLevel(3);
        }
        return valid;
    }



}
