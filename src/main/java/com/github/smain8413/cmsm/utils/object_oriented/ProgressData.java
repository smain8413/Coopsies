package com.github.smain8413.cmsm.utils.object_oriented;

import com.github.smain8413.cmsm.Cmsm;
import com.github.smain8413.cmsm.commands.VoteResetCommand;
import com.github.smain8413.cmsm.utils.functional.SeedSearchHelper;
import com.github.smain8413.cmsm.utils.functional.WorldReset;
import net.minecraft.nbt.*;
import net.minecraft.network.MessageType;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.*;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.WorldSavePath;
import net.minecraft.world.GameMode;
import org.apache.commons.lang3.NotImplementedException;

import java.io.DataInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.GZIPInputStream;

public class ProgressData { //TODO add seed config to progress data
    public final MinecraftServer server;
    private ProgressDataHelper.ProgressionLevel progressionLevel; // maybe still usable in the future
    public ProgressDataHelper.ProgressionLevel winCondition = ProgressDataHelper.ProgressionLevel.END_PORTAL;
    public int playersToFinish; // Consider removing
    public float voteFinishEarlyPercentage;
    public List<ServerPlayerEntity> playerFinishList = new ArrayList<>();
    public final List<ServerPlayerEntity> votesToFinish = new ArrayList<>();
    public float finishEarlyPercentage; // 0.00f-1.00f
    // player permissions pertain to voting as well as config
    protected final Map<ServerPlayerEntity, ProgressDataHelper.ResetPermissions> playerPermissionsMap = new HashMap<>();

    public ProgressDataHelper.ProgressionLevel getProgressionLevel() {
        return progressionLevel;
    }

    public void setProgressionLevel(ProgressDataHelper.ProgressionLevel progressionLevel) {
        if(getProgressionLevel().compareTo(progressionLevel) < 0) {
            this.progressionLevel = progressionLevel;
        }
    }

    public void addPlayerFinish(ServerPlayerEntity player, ProgressDataHelper.ProgressionLevel sourceProgression) {
        if (playerFinishList.contains(player)
//                || progressionLevel.compareTo(winCondition) <= 0
                || sourceProgression.compareTo(winCondition) <= 0)return;
        playerFinishList.add(player);
        MutableText[] messageParts = {
                player.getName().copy().formatted(Formatting.YELLOW).shallowCopy(),
                new LiteralText(" finished the run!\n").copy(),
                new LiteralText("Finishers: ").copy(),
                new LiteralText((playerFinishList.size()) + "").copy(),
                new LiteralText( "/").copy(),
                new LiteralText(((playersToFinish == -1 ? getCurrentPLAYERCount() : playersToFinish)) + "").copy()};
        server.getPlayerManager().broadcastChatMessage(
                (messageParts[0].append(messageParts[1].formatted(Formatting.WHITE)))
                        .append((messageParts[2].append(messageParts[3].append(messageParts[4]).append(messageParts[5])))
                                .formatted(Formatting.ITALIC).formatted(Formatting.GRAY).formatted(Formatting.UNDERLINE)),
                MessageType.CHAT, player.getUuid());
        int playersFinished = playerFinishList.size();
        player.setGameMode(GameMode.SPECTATOR);
        if (playersFinished >= (playersToFinish == -1 ? getCurrentPLAYERCount() : playersToFinish)) {
            finish();
        }
    }

    public int  getCurrentPLAYERCount() {
        return (int)server.getPlayerManager().getPlayerList().stream().filter(p -> getPlayerPermissions(p).compareTo(ProgressDataHelper.ResetPermissions.PLAYER) >= 0).count();
    }

    public void addVoteToFinish(ServerPlayerEntity player) {
        if (votesToFinish.contains(player))return;
        voteFinishEarlyPercentage = Math.max(Math.min(voteFinishEarlyPercentage, 1f), 0f);
        votesToFinish.add(player);
        int currentPlayerCount = getCurrentPLAYERCount();
        MutableText[] messageParts = {
                player.getName().copy().formatted(Formatting.YELLOW).shallowCopy(),
                new LiteralText(" voted to reset early.\n").copy(),
                new LiteralText("Current votes: ").copy(),
                new LiteralText((votesToFinish.size()) + "").copy(),
                new LiteralText( "/").copy(),
                new LiteralText((Math.max((int)(voteFinishEarlyPercentage * currentPlayerCount), 1)) + "").copy()};

        server.getPlayerManager().broadcastChatMessage(
                (messageParts[0].append(messageParts[1].formatted(Formatting.WHITE)))
                        .append((messageParts[2].append(messageParts[3].append(messageParts[4]).append(messageParts[5]))).styled(style -> {
                            style = style.setHoverEvent(HoverEvent.Action.SHOW_TEXT.buildHoverEvent(new LiteralText("Vote")));
                            return style.withClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, '/' + VoteResetCommand.commandString));
                        }).formatted(Formatting.ITALIC).formatted(Formatting.GRAY).formatted(Formatting.UNDERLINE)),
                MessageType.CHAT, player.getUuid());
        if ((float)votesToFinish.size() / currentPlayerCount >= voteFinishEarlyPercentage) {  // Perhaps add a player counter
            finish();
        }
    }

    public Map<ServerPlayerEntity, ProgressDataHelper.ResetPermissions> getPlayerPermissionsMap() {
        return playerPermissionsMap;
    }

    public void setPlayerPermissions(ServerPlayerEntity player, ProgressDataHelper.ResetPermissions permissions) {
        playerPermissionsMap.replace(player, permissions);
        if (!playerPermissionsMap.containsKey(player)) {
            playerPermissionsMap.put(player, permissions);
        }
    }

    public ProgressDataHelper.ResetPermissions getPlayerPermissions(ServerPlayerEntity player) {
        if (!playerPermissionsMap.containsKey(player)) playerPermissionsMap.put(player,
                player.hasPermissionLevel(4) ? ProgressDataHelper.ResetPermissions.OWNER : ProgressDataHelper.ResetPermissions.PLAYER);
        return playerPermissionsMap.get(player);
    }

    // reset progress data on run completion
    public void reset() {
        progressionLevel = ProgressDataHelper.ProgressionLevel.SPAWN;
        playerFinishList.clear();
        votesToFinish.clear();
    }

    public void finish() { // TODO place filter generator seed (call) here
//        SeedSearchHelper.getSeedLinesFromArgs()
        finish(new Random().nextLong());
    }

    public void finish(long seed) {
        reset();
        WorldReset.Reset(server, seed);
    }

    public ProgressData(MinecraftServer server) {
        this.server = server;
        if (!getProgressDataPath(server).toFile().exists()) {
            createSavePath();
            loadDefaults();
            return;
        }
        GZIPInputStream gzip;
        CompoundTag nbt;
        try {
            gzip = new GZIPInputStream(Files.newInputStream(getProgressDataPath(server)));
            nbt = NbtIo.read(new DataInputStream(gzip));
        } catch (IOException e) {
//            throw new RuntimeException(e);
            Cmsm.LOGGER.fatal(e.fillInStackTrace());
            return;
        }
        setFromSaveDataNBT(nbt);
    }

    public CompoundTag getSaveDataNBT() {
        CompoundTag fileTag = new CompoundTag();
        CompoundTag tag = new CompoundTag();
        // current world
        tag.put("progression_level", IntTag.of(progressionLevel.ordinal()));
        // config
        tag.put("players_to_finish", IntTag.of(playersToFinish));
        tag.put("finish_early_percentage", FloatTag.of(finishEarlyPercentage));
        tag.putFloat("vote_finish_percentage", voteFinishEarlyPercentage);
        CompoundTag votesList = new CompoundTag();
        for (ServerPlayerEntity player: votesToFinish) {
            if (player == null) break;
            votesList.putUuid(player.getName().asString(), player.getUuid());
        }
        tag.put("votes_finish_early", votesList);
        CompoundTag finishes = new CompoundTag();
        for (ServerPlayerEntity player : playerFinishList) {
            if (player == null) break;
            finishes.putUuid(player.getName().asString(), player.getUuid());
        }
        tag.put("finishes", finishes);
        // player permissions
        CompoundTag playerPerms = new CompoundTag();
        for (ServerPlayerEntity player: playerPermissionsMap.keySet()) {
            playerPerms.putInt(player.getUuid().toString(), getPlayerPermissions(player).ordinal());
        }
        tag.put("player_permissions", playerPerms);
        fileTag.put("progress_data", tag);
        return fileTag;
    }

    protected void setFromSaveDataNBT(CompoundTag nbt) {
        CompoundTag pData = nbt.getCompound("progress_data");
        progressionLevel = ProgressDataHelper.ProgressionLevel.values()[pData.getInt("progression_level")];
        playersToFinish = pData.getInt("players_to_finish");
        finishEarlyPercentage = pData.getFloat("finish_early_percentage");
        voteFinishEarlyPercentage = pData.getFloat("vote_finish_percentage");
        CompoundTag playerPerms = pData.getCompound("player_permissions");
        ServerPlayerEntity player;
        for (String uuid : playerPerms.getKeys()) {
            if (server.getPlayerManager() == null) break;
            player = ProgressDataHelper.getPlayerFromUUID(uuid);
            if (player == null) continue;
            playerPermissionsMap.put(player, ProgressDataHelper.ResetPermissions.values()[playerPerms.getInt(uuid)]);
        }
        CompoundTag finishes = pData.getCompound("finishes");
        for (String name : finishes.getKeys()) {
            if (server.getPlayerManager() == null) break;
            String uuid = String.valueOf(finishes.getUuid(name));
            player = ProgressDataHelper.getPlayerFromUUID(uuid);
            if (player == null) continue;
            playerFinishList.add(player);
        }
        CompoundTag finishVotes = pData.getCompound("votes_finish_early");
        for (String name: finishVotes.getKeys()) {
            String uuid = String.valueOf(finishVotes.getUuid(name));
            votesToFinish.add(ProgressDataHelper.getPlayerFromUUID(uuid));
        }
    }

    protected void loadDefaults() {
        reset();
        playersToFinish = -1;
        finishEarlyPercentage = 1.00f; // 0 - 1
        voteFinishEarlyPercentage = .7f;
        winCondition = ProgressDataHelper.ProgressionLevel.END_PORTAL;
    }

    public static Path getProgressDataPath(MinecraftServer server) {
//        System.out.println("hi");
        String rootPath = server.getSavePath(WorldSavePath.ROOT).toString();

        switch (Util.getOperatingSystem()) {
            case OSX:
                rootPath = rootPath.substring(0, rootPath.lastIndexOf("/"));
                break;
            case WINDOWS:
                rootPath = rootPath.substring(0, rootPath.lastIndexOf("\\"));
                break;
            default:
                throw new NotImplementedException("unsupported os");
        }

        Path path = Paths.get(rootPath);
        return path.resolve(Cmsm.MODID).resolve(Cmsm.MODID + ".dat");
    }

    private void createSavePath() {
        String rootPath = server.getSavePath(WorldSavePath.ROOT).toString();
        switch (Util.getOperatingSystem()) {
            case OSX:
                rootPath = rootPath.substring(0, rootPath.lastIndexOf("/"));
                break;
            case WINDOWS:
                rootPath = rootPath.substring(0, rootPath.lastIndexOf("\\"));
                break;
            default:
                throw new NotImplementedException("unsupported os");
        }
        Path path = Paths.get(rootPath);
        try {
            Files.createDirectory(path.resolve(Cmsm.MODID));
            Files.createFile(path.resolve(Cmsm.MODID).resolve(Cmsm.MODID + ".dat"));
        } catch (IOException e) {
            Cmsm.LOGGER.fatal(e.fillInStackTrace());
        }
    }

    public static class ProgressDataHelper {
        public enum ResetPermissions {
            SPECTATOR,
            ADVENTURER,
            PLAYER,
            ADMIN,
            OWNER
        }
        public enum ProgressionLevel { // Event has happened
            SPAWN,
            NETHER, // not impl
            BASTION, // not impl
            FORTRESS, // not impl
            END, // not impl
            DRAGON,
            END_PORTAL,
            WITHER, // not impl
        }

        public static ServerPlayerEntity getPlayerFromUUID(String uuid) {
            return Cmsm.SERVER.getPlayerManager().getPlayer(UUID.fromString(uuid));
        }
    }
}

