package com.github.smain8413.cmsm.commands;


import com.github.smain8413.cmsm.Cmsm;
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

import java.io.*;
import java.util.Arrays;
import java.util.UUID;

@SuppressWarnings("SameReturnValue")
public class ResetCommand extends BaseCoopsiesCommand {

    @Override
    public void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
                        CommandManager.literal("coopsies:reset_world").requires(source->hasPermissionLevel(source, ProgressData.ProgressDataHelper.ResetPermissions.ADMIN))
                                .then(CommandManager.argument("filter_args", StringArgumentType.string()) //TODO make this more proper (it should work as a filter override of sorts [with more options])
                                        .executes(commandContext-> {
                                            String[] args = StringArgumentType.getString(commandContext, "filter_args").split(" ");
                                            if (!Arrays.asList(args).contains("-s")) {
                                                args = ArrayUtils.addAll(new String[]{"-s", String.valueOf(commandContext.getSource().getMinecraftServer().getOverworld().getSeed())}, args);
                                            }
                                            System.out.println(Arrays.toString(args));
                                            System.out.println(Arrays.binarySearch(args, "-s"));
                                            System.out.println(args[1]);
                                            if (!Arrays.asList(args).contains("-e")) {
                                                args = ArrayUtils.addAll(new String[] { "-e", String.valueOf(Long.parseLong(args[(Arrays.binarySearch(args, "-s") + 1) < 0 ? 1 : Arrays.binarySearch(args, "-s") + 1 ]) + 100000L)}, args);
                                            }
                                            try {
                                                String result = SeedSearchHelper.getSeedLinesFromArgs(args);
                                                long seedResult = SeedSearchHelper.randomSeedFromMultiple(result);
                                                commandContext.getSource().sendFeedback(new LiteralText("Next seed: " + seedResult), false);
                                            } catch (IOException e) {
                                                commandContext.getSource().sendError(new LiteralText(e.getMessage()));
                                                return -1;
                                            }
                                            //TODO add finish with a seed parameter for resets with new seed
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
