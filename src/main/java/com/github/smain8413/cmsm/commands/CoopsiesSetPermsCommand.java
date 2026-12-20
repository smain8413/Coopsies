package com.github.smain8413.cmsm.commands;

import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData.ProgressDataHelper.ResetPermissions;
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.command.arguments.GameProfileArgumentType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.LiteralText;
import net.minecraft.util.Formatting;

import java.util.Collection;
import java.util.Locale;
import java.util.Objects;

public class CoopsiesSetPermsCommand extends BaseCoopsiesCommand {
    public void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        LiteralArgumentBuilder<ServerCommandSource> argumentBuilder = CommandManager.literal("coopsies:set_reset_perms").requires(source -> hasPermissionLevel(source, ResetPermissions.OWNER));

        ResetPermissions[] permissionsList = ResetPermissions.values();
        for (ResetPermissions permission : permissionsList) {
            argumentBuilder
                    .then(CommandManager.argument("target", GameProfileArgumentType.gameProfile())
                    .then(CommandManager.literal(permission.name().toLowerCase(Locale.ROOT))
                    .executes(context -> setPermissions(context, permission))));
        }
        dispatcher.register(argumentBuilder);
    }

    protected static int setPermissions(CommandContext<ServerCommandSource> context, ResetPermissions permission) {
        ProgressData data = ((ServerExtras)context.getSource().getMinecraftServer()).coopsies$getProgressData();
        if (!ResetCommand.hasPermissionLevel(context.getSource(), permission)) { //TODO rewrite with compare so it must be below
            context.getSource().sendError(new LiteralText("Permission level must be below your own").formatted(Formatting.RED));
            return -1;
        }
        Collection<GameProfile> target;
        try {
            target = GameProfileArgumentType.getProfileArgument(context, "target");
        } catch (CommandSyntaxException e) {
            context.getSource().sendError(new LiteralText("Invalid player in command").formatted(Formatting.RED));
            return -1;
        }
        for (GameProfile profile : target) {
            if(profile == null)break;
            ServerPlayerEntity player = context.getSource().getMinecraftServer().getPlayerManager().getPlayer(profile.getId());
            try {
                if (data.getPlayerPermissions(player).compareTo(data.getPlayerPermissions(context.getSource().getPlayer())) <= 0 && !Objects.equals(player, context.getSource().getPlayer())) {
                    context.getSource().sendError(new LiteralText("permissions too low to affect " + player.getName()).formatted(Formatting.RED));
                    continue;
                }
            } catch (CommandSyntaxException ignored) {
            }
            data.setPlayerPermissions(player, permission);
            context.getSource().sendFeedback(
                    new LiteralText("Updated " + profile.getName() + "'s permissions to "
                            + data.getPlayerPermissions(player).name().toLowerCase()).formatted(Formatting.GRAY, Formatting.ITALIC), true);
        }
        return 1;
    }
}
