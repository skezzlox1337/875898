package ru.yourname.visuals.client.modules;

import net.minecraft.client.MinecraftClient;

public class FullbrightModule extends Module {
    public FullbrightModule() {
        super("Fullbright", "Visuals");
    }

    @Override
    public void onEnable() {
        MinecraftClient.getInstance().options.getGamma().setValue(16.0);
    }

    @Override
    public void onDisable() {
        MinecraftClient.getInstance().options.getGamma().setValue(1.0);
    }
}
