package com.github.smain8413.cmsm.commands;


import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.github.smain8413.cmsm.utils.functional.SeedSearchHelper;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.network.MessageType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.LiteralText;
import net.minecraft.util.Formatting;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.util.Arrays;
import java.util.UUID;

@SuppressWarnings("SameReturnValue")
public class ResetCommand extends BaseCoopsiesCommand {

    private static final Logger log = LogManager.getLogger(ResetCommand.class);

    @Override
    public void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
                        CommandManager.literal("coopsies:reset_world").requires(source->hasPermissionLevel(source, ProgressData.ProgressDataHelper.ResetPermissions.ADMIN))
                                .then(CommandManager.argument("filter_args", StringArgumentType.string()) // works alright
                                        .executes(commandContext-> {
                                            String[] args = StringArgumentType.getString(commandContext, "filter_args").split(" ");
                                            if (!Arrays.asList(args).contains("-s")) {
                                                args = ArrayUtils.addAll(new String[]{"-s", String.valueOf(commandContext.getSource().getMinecraftServer().getOverworld().getSeed())}, args);
                                            }
                                            if (!Arrays.asList(args).contains("-e")) {
                                                args = ArrayUtils.addAll(new String[] { "-e", String.valueOf(Long.parseLong(args[(Arrays.binarySearch(args, "-s") + 1) < 0 ? 1 : Arrays.binarySearch(args, "-s") + 1 ]) + args[args.length - 1].length() * 5000L)}, args);
                                            }
                                            System.out.println(Arrays.toString(args));
                                            try {
                                                String result = SeedSearchHelper.getSeedLinesFromArgs(args);
                                                long seedResult = SeedSearchHelper.randomSeedFromMultiple(result);
                                                commandContext.getSource().sendFeedback(new LiteralText("Next seed: " + seedResult), false);
                                                ProgressData progressData = ((ServerExtras)commandContext.getSource().getMinecraftServer()).coopsies$getProgressData();
                                                System.out.println(seedResult);
                                                progressData.finish(seedResult);
                                            } catch (IOException e) {
                                                commandContext.getSource().sendError(new LiteralText(e.getMessage()));
                                                log.error("e: ", e);
                                                return -1;
                                            }
                                            return 1;
                                        }))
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
