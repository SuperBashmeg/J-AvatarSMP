package net.nebulabyte.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import net.nebulabyte.J_AvatarSMP;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigManager {

    // We register an InstanceCreator. This tells Gson:
    // "When you need a WorldConfig, call 'new WorldConfig()' first
    // so we get the default values, THEN read the JSON."
    private static final Gson GSON = new GsonBuilder()
            .registerTypeAdapter(WorldConfig.class, new InstanceCreator<WorldConfig>() {
                @Override
                public WorldConfig createInstance(Type type) {
                    return new WorldConfig(); // This ensures defaults (e.g. true) are respected!
                }
            })
            .setPrettyPrinting()
            .create();

    private static final String CONFIG_FILENAME = "j_avatarsmp-world-config.json";


    public static void loadConfig(Path worldPath) {
        Path configPath = worldPath.resolve(CONFIG_FILENAME);
        J_AvatarSMP.LOGGER.info("Loading World Config from: " + configPath.toString());
        // 1. If file missing, create fresh one
        if (!Files.exists(configPath)) {
            J_AvatarSMP.LOGGER.info("Config missing, creating default...");
            saveConfig(configPath, new WorldConfig());
            return;
        }

        // 2. Load and Merge
        try {
            String json = Files.readString(configPath);

            // Because of the InstanceCreator, this object starts with YOUR defaults,
            // and only values present in the JSON are updated.
            WorldConfig loadedConfig = GSON.fromJson(json, WorldConfig.class);

            // 3. AUTO-UPDATE THE FILE
            // If we added new fields in the code, they are currently only in memory.
            // If we removed fields from code, they are still in the file.
            // Saving now re-writes the file to match the current Code version perfectly.
            saveConfig(configPath, loadedConfig);

            // Update global instance
            WorldConfig.setInstance(loadedConfig);

        } catch (IOException e) {
            J_AvatarSMP.LOGGER.info("Failed to load config (using defaults): " + e.getMessage());
            WorldConfig.setInstance(new WorldConfig());
            // Optional: Backup the broken file so user doesn't lose data
        }
    }

    // NEW: Simpler save method that uses the stored path
    public static void saveConfig(Path path, WorldConfig config) {
        try {
            String json = GSON.toJson(config);
            Files.writeString(path, json);
        } catch (IOException e) {
            J_AvatarSMP.LOGGER.info("Failed to save config: " + e.getMessage());
        }
    }

}