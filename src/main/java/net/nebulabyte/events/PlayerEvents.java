package net.nebulabyte.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.nebulabyte.J_AvatarSMP;
import net.nebulabyte.Skill;
import net.nebulabyte.config.WorldConfig;
import net.nebulabyte.utils.ModUtils;

import static net.nebulabyte.components.MyComponents.SKILL;

public class PlayerEvents {
    public static void register() {
        ServerPlayConnectionEvents.JOIN.register((ServerPlayNetworkHandler handler, PacketSender sender, MinecraftServer server) -> {
            // Get the player who joined
            ServerPlayerEntity player = handler.getPlayer();
            var recipeId = net.minecraft.util.Identifier.of(J_AvatarSMP.MOD_ID, "soul_recipe");
            var recipeEntry = server.getRecipeManager().get(recipeId);

            if (recipeEntry.isPresent()) {
                // Unlock it
                if (WorldConfig.get().enableSoulCrafting) handler.player.unlockRecipes(java.util.List.of(recipeEntry.get()));
            } else {
                // If this prints, your JSON file is broken or named wrong
                System.out.println("ERROR: Could not find recipe: " + recipeId);
            }
            if (SKILL.get(player).getSkill() == Skill.None) {
                ModUtils.giveRandomSkill(player);
            }
            else {
                J_AvatarSMP.LOGGER.info(player.getName().getString() + " has joined the server!, existing skill: " + SKILL.get(player).getSkill().name());
            }
            SKILL.get(player).update_attributes_based_on_skill();
        });

        ServerPlayerEvents.AFTER_RESPAWN.register((ServerPlayerEntity oldPlayer, ServerPlayerEntity newPlayer, boolean alive) -> {
            // 'alive' is true if they returned from the End, false if they actually died and respawned
            if (!alive) {
                SKILL.get(newPlayer).update_attributes_based_on_skill();
                System.out.println(newPlayer.getName().getString() + " has respawned after death.");

                // Example: Give them a starter item on respawn
                // newPlayer.giveItemStack(new ItemStack(Items.APPLE));
            }
        });
    }
}
