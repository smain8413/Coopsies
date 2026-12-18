package com.github.smain8413.cmsm.utils.object_oriented;

import com.github.smain8413.cmsm.Cmsm;
import com.github.smain8413.cmsm.reset.WorldReset;
import net.minecraft.nbt.*;
import net.minecraft.network.MessageType;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.LiteralText;
import net.minecraft.util.Util;
import net.minecraft.util.WorldSavePath;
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
//    public boolean dragonAlive;
    private ProgressDataHelper.ProgressionLevel progressionLevel;
    public final ProgressDataHelper.ProgressionLevel winCondition = ProgressDataHelper.ProgressionLevel.END_PORTAL;
    public int playersFinished;
    public int playersToFinish;
    public float voteFinishEarlyPercentage;
    public final List<ServerPlayerEntity> votesToFinish = new ArrayList<>();
    public float finishEarlyPercentage; // 0.00f-1.00f
    // player permissions pertain to voting as well as config
    protected final Map<ServerPlayerEntity, ProgressDataHelper.ResetPermissions> playerPermissionsMap = new HashMap<>();

    public ProgressDataHelper.ProgressionLevel getProgressionLevel() {
        return progressionLevel;
    }

    public void setProgressionLevel(ProgressDataHelper.ProgressionLevel progressionLevel) {
        this.progressionLevel = progressionLevel;
//        server.save(true, true,true);
        if (progressionLevel.compareTo(winCondition) >= 0 && playersToFinish <= 0) { // Works in singleplayer but not multiplayer
            finish();
        }
    }

    public void addPlayerFinish(ServerPlayerEntity player) {
        playersFinished++;
        if (playersFinished >= playersToFinish || (float) playersFinished / server.getCurrentPlayerCount() >= finishEarlyPercentage) {
            finish();
//            return;
        }
    }

    public void addVoteToFinish(ServerPlayerEntity player /*add perms*/) {
//        voteFinishEarly++;
//        System.out.println("player voted");
        if (votesToFinish.contains(player))return;

        votesToFinish.add(player);
        server.getPlayerManager().broadcastChatMessage(new LiteralText(player.getName().asString() + " voted to reset early.\nCurrent votes: " + (votesToFinish.size()) + "/" + (
                (int)(voteFinishEarlyPercentage * server.getCurrentPlayerCount()) + 1)), MessageType.CHAT, player.getUuid());
        if ((float)votesToFinish.size() / server.getCurrentPlayerCount() >= voteFinishEarlyPercentage) {  // Perhaps add a player counter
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
        playersFinished = 0;
        votesToFinish.clear();
    }

    public void finish() {
        reset();
        WorldReset.Reset(server);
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
        tag.put("players_finished", IntTag.of(playersFinished));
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
        playersFinished = pData.getInt("players_finished");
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
            ADVENTURER,
            PLAYER,
            ADMIN,
            OWNER
        }
        public enum ProgressionLevel { // Event has happened
            SPAWN,
            NETHER,
            BASTION,
            FORTRESS,
            END,
            DRAGON,
            END_PORTAL,
            WITHER,
        }

        public static ServerPlayerEntity getPlayerFromUUID(String uuid) {
            return Cmsm.SERVER.getPlayerManager().getPlayer(UUID.fromString(uuid));
        }

    }
}

