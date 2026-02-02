package net.nebulabyte.utils;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.nebulabyte.Skill;
import net.nebulabyte.config.WorldConfig;

import static net.nebulabyte.components.MyComponents.SKILL;

public class ModUtils {
    public static void giveAvatarToRandomPlayer(MinecraftServer server) {
        var players = server.getPlayerManager().getPlayerList();
        if (players.isEmpty()) {
            return;
        }
        var alivePlayers = new java.util.ArrayList<ServerPlayerEntity>();
        for (ServerPlayerEntity player : players) {
            if (!player.isDead()) {
                alivePlayers.add(player);
            }
        }
        if (WorldConfig.get().onlyAlivePlayersCanGetAvatar && !alivePlayers.isEmpty()) {
            players = alivePlayers;
        }

        int randomIndex = (int) (Math.random() * players.size());
        PlayerEntity randomPlayer = players.get(randomIndex);

        randomPlayer.sendMessage(Text.literal("You have been granted the Avatar skill!").formatted(Formatting.DARK_GREEN), false);
        server.getPlayerManager().broadcast(Text.empty()
                        .append(Text.literal("HiddenName").formatted(Formatting.OBFUSCATED).formatted(Formatting.DARK_RED, Formatting.OBFUSCATED))
                        .append(Text.literal(" has been chosen as the new Avatar!").formatted(Formatting.DARK_RED)),
                false);
        SKILL.get(randomPlayer).setSkill(Skill.Avatar);
    }

    public static void giveRandomSkill(PlayerEntity player) {
        Skill[] skills = {Skill.Strength, Skill.Agility, Skill.Resistance};
        int randomIndex = (int) (Math.random() * skills.length);
        Skill randomSkill = skills[randomIndex];
        SKILL.get(player).setSkill(randomSkill);
        player.sendMessage(Text.literal("You have been granted the " + randomSkill.name() + " skill!").formatted(Formatting.DARK_GREEN), false);
    }

    public static boolean isInteger(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isDouble(String s) {
        try {
            Double.parseDouble(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
