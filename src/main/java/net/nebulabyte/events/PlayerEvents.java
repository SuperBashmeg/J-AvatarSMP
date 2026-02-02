package net.nebulabyte.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.nebulabyte.J_AvatarSMP;
import net.nebulabyte.Skill;
import net.nebulabyte.config.WorldConfig;
import net.nebulabyte.utils.ModUtils;

import java.util.List;

import static net.nebulabyte.components.MyComponents.SKILL;

public class PlayerEvents {
    public static void register() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();

            // 1. Handle Soul Crafting Recipe
            var soulRecipeId = Identifier.of(J_AvatarSMP.MOD_ID, "soul_recipe");
            server.getRecipeManager().get(soulRecipeId).ifPresent(recipe -> {
                if (WorldConfig.get().enableSoulCrafting) {
                    player.unlockRecipes(List.of(recipe));
                }
            });

            // 2. Skill Logic
            var playerSkill = SKILL.get(player);
            if (playerSkill.getSkill() == Skill.None) {
                ModUtils.giveRandomSkill(player);
            } else {
                J_AvatarSMP.LOGGER.info("{} joined! Skill: {}",
                        player.getName().getString(),
                        playerSkill.getSkill().name());
            }

            playerSkill.update_attributes_based_on_skill();
        });

        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            if (!alive) {
                SKILL.get(newPlayer).update_attributes_based_on_skill();
                System.out.println(newPlayer.getName().getString() + " respawned.");
            }
        });
    }
}
