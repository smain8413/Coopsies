package com.github.smain8413.cmsm.commands;

import com.github.smain8413.cmsm.Cmsm;
import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.command.ServerCommandSource;

public abstract class BaseCoopsiesCommand {
    public static String commandString = "coopsies:null";

    final ProgressData.ProgressDataHelper.ResetPermissions permissionRequired = ProgressData.ProgressDataHelper.ResetPermissions.ADMIN;

    public abstract void register(CommandDispatcher<ServerCommandSource> dispatcher);

    static boolean hasPermissionLevel(ServerCommandSource source, ProgressData.ProgressDataHelper.ResetPermissions permissionLevel) {
        ProgressData progressData = ((ServerExtras)source.getMinecraftServer()).coopsies$getProgressData();
        boolean valid;
        try {
            valid = progressData.getPlayerPermissions(source.getPlayer()).compareTo(permissionLevel) >= 0;
        } catch (CommandSyntaxException e) {
            Cmsm.LOGGER.error(e.getStackTrace());
            valid = source.hasPermissionLevel(3);
        }
        return valid;
    }

    boolean hasValidPermissions(ServerCommandSource source) {
        ProgressData progressData = ((ServerExtras) source.getMinecraftServer()).coopsies$getProgressData();
        boolean valid;
        try {
            valid = progressData.getPlayerPermissions(source.getPlayer()).compareTo(permissionRequired) >= 0;
        } catch (CommandSyntaxException e) {
            Cmsm.LOGGER.error(e.getStackTrace());
            valid = source.hasPermissionLevel(3);
        }
        return valid;
    }

}
