package com.github.smain8413.cmsm.utils.object_oriented;

import net.minecraft.client.MinecraftClient;

@FunctionalInterface
public interface ReturnRequestAction {
    void returned(MinecraftClient client);
}
