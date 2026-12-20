package com.github.smain8413.cmsm.commands;

import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.network.MessageType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.LiteralText;
import net.minecraft.util.Formatting;

import java.util.Objects;
import java.util.UUID;

public class MaxLobbySizeCommand extends BaseCoopsiesCommand {
    public static String commandString = "coopsies:lobby_size";

    public void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(CommandManager.literal(commandString).requires(this::hasValidPermissions)
                .then(CommandManager.argument("players_to_finish", IntegerArgumentType.integer(1))
                .executes((context) -> {
                    int newVal = IntegerArgumentType.getInteger(context, "players_to_finish");
                    ProgressData data = ((ServerExtras)context.getSource().getMinecraftServer()).coopsies$getProgressData();
                    context.getSource().sendFeedback(new LiteralText("players expected to finish changed (" + data.playersToFinish + " -> " + newVal + ")").formatted(Formatting.GRAY, Formatting.ITALIC), true);
                    data.playersToFinish = newVal;
                    return 1;
                })).then(CommandManager.literal("players_in_lobby").executes(context -> {
                    ProgressData data = ((ServerExtras) context.getSource().getMinecraftServer()).coopsies$getProgressData();
                    context.getSource().sendFeedback(new LiteralText("players expected to finish depends on player count (currently " + context.getSource().getMinecraftServer().getCurrentPlayerCount() + ")").formatted(Formatting.GRAY, Formatting.ITALIC), true);
                    return data.playersToFinish = -1;
                })).executes(commandContext -> {
                    Objects.requireNonNull(commandContext.getSource().getMinecraftServer().getPlayerManager().getPlayer(
                            commandContext.getSource().getPlayer().getUuid())).sendMessage(
                            new LiteralText("players expected to finish: " + ((ServerExtras) commandContext.getSource().getMinecraftServer()).coopsies$getProgressData().playersToFinish), false);
                    return 1;
                }));
    }
}
