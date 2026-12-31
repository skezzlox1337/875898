package ru.yourname.visuals.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import ru.yourname.visuals.client.gui.VisualsScreen;
import ru.yourname.visuals.client.modules.ModuleManager;

public class VisualsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        ConfigManager.load();
        Keybinds.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (Keybinds.OPEN_MENU.wasPressed() && client.currentScreen == null) {
                client.setScreen(new VisualsScreen());
            }
            ModuleManager.onTick();
        });
    }
}
