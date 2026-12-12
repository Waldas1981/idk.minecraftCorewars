package com.corewars.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.platform.InputConstants;

public final class CoreWarsClient implements ClientModInitializer {
    private static KeyMapping openMenu;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(ResourceLocation.fromNamespaceAndPath("corewars", "controls"));
        openMenu = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.corewars.open_menu", InputConstants.Type.KEYBOARD, InputConstants.KEY_K, category));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) {
                if (client.player != null && client.screen == null) client.setScreen(new CoreWarsScreen());
            }
        });
    }

    static void command(String input) {
        Minecraft client = Minecraft.getInstance();
        LocalPlayer player = client.player;
        if (player != null && player.connection != null) player.connection.sendCommand("corewars " + input);
        else if (player != null) player.displayClientMessage(Component.literal("No server connection."), false);
    }
}
