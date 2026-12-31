package ru.yourname.visuals.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.loader.api.FabricLoader;
import ru.yourname.visuals.client.modules.Module;
import ru.yourname.visuals.client.modules.ModuleManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("visuals.json");

    public static void save() {
        Map<String, Boolean> data = new HashMap<>();
        for (Module m : ModuleManager.modules) {
            data.put(m.getName(), m.isEnabled());
        }
        try {
            Files.writeString(CONFIG_PATH, GSON.toJson(data));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) return;
        try {
            String json = Files.readString(CONFIG_PATH);
            Map<String, Boolean> data = GSON.fromJson(json, new TypeToken<Map<String, Boolean>>(){}.getType());
            if (data == null) return;
            for (Module m : ModuleManager.modules) {
                Boolean state = data.get(m.getName());
                if (state != null && state != m.isEnabled()) {
                    m.toggle();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
