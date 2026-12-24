package com.github.smain8413.cmsm.utils.object_oriented;

import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.*;

public class SerializableServerData implements Serializable {
    private final PlayerManager playerManager;
    private final ProgressData progressData;
    private final ReturnRequestAction returnAction;
    boolean request;
    // Update this in due time
    public SerializableServerData(@NotNull MinecraftServer server, @Nullable ReturnRequestAction returnAction) {
        this.playerManager = server.getPlayerManager();
        this.progressData = ((ServerExtras) server).coopsies$getProgressData();
        this.returnAction = returnAction;
        request = false;
    }

    public SerializableServerData(@NotNull ReturnRequestAction returnAction) {
        playerManager = null;
        progressData = null;
        this.returnAction = returnAction;
        request = true;
    }

    public static byte @NotNull [] serialize(SerializableServerData data) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream)) {
            objectOutputStream.writeObject(data);
            objectOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static SerializableServerData deserialize(byte[] data) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(data);
        try (ObjectInputStream inputStream = new ObjectInputStream(byteArrayInputStream)) {
            return (SerializableServerData) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public PlayerManager getPlayerManager() {
        return playerManager;
    }

    public ProgressData getProgressData() {
        return progressData;
    }

    public ReturnRequestAction getReturnAction() {
        return returnAction;
    }
}
