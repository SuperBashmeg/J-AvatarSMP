package net.nebulabyte;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.util.WorldSavePath;
import net.nebulabyte.config.ConfigManager;
import net.nebulabyte.events.ModCombatEvents;
import net.nebulabyte.events.PlayerEvents;
import net.nebulabyte.items.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class J_AvatarSMP implements ModInitializer {
	public static final String MOD_ID = "j_avatarsmp";
    public static final String VERSION = "1.21.1-1.1.6";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        LOGGER.info("Initializing J-AVATAR SMP Mod");
        Commands.registerCommands();
        ModItems.registerItems();
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
        PlayerEvents.register();
        ModCombatEvents.register();

        ServerLifecycleEvents.SERVER_STARTING.register(server -> {

            // Get the root directory of the save (e.g., .minecraft/saves/MyWorld)
            // WorldSavePath.ROOT points to the main folder of the save
            var worldPath = server.getSavePath(WorldSavePath.ROOT);

            J_AvatarSMP.LOGGER.info("Loading config from: " + worldPath);

            // Load the config specifically for this world
            ConfigManager.loadConfig(worldPath);
        });

	}
}