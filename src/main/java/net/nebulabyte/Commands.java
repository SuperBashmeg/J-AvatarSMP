package net.nebulabyte;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.nebulabyte.config.ConfigManager;
import net.nebulabyte.config.WorldConfig;
import net.nebulabyte.utils.ModUtils;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

import static net.nebulabyte.components.MyComponents.SKILL;


public class Commands {
    public static void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("setskill")
                    .requires(source -> source.hasPermissionLevel(2))
                    .then(CommandManager.argument("target", EntityArgumentType.player())
                            .then(CommandManager.argument("skill", StringArgumentType.word()) // Changed to word() for single words
                                    // This adds the tab-completion suggestions
                                    .suggests((context, builder) -> CommandSource.suggestMatching(
                                            // List of suggestions
                                            List.of("strength", "agility", "resistance", "avatar"),
                                            builder
                                    ))
                                    .executes(context -> {
                                        String skillStr = StringArgumentType.getString(context, "skill");
                                        ServerPlayerEntity targetPlayer = EntityArgumentType.getPlayer(context, "target");

                                        // Try to find the skill in the Enum matching the string
                                        Skill skill = null;

                                        // This loop replaces the long if/else chain
                                        for (Skill s : Skill.values()) {
                                            if (s.name().equalsIgnoreCase(skillStr)) {
                                                skill = s;
                                                break;
                                            }
                                        }

                                        // Handle invalid input (if the user typed something that isn't in the suggestions)
                                        if (skill == null) {
                                            context.getSource().sendFeedback(
                                                    () -> Text.literal("Invalid skill: " + skillStr + ". Valid skills are: strength, agility, resistance, avatar."),
                                                    false
                                            );
                                            return 0;
                                        }

                                        // Apply the skill
                                        SKILL.get(targetPlayer).setSkill(skill);
                                        SKILL.get(targetPlayer).update_attributes_based_on_skill();

                                        // We need a final variable for the lambda below
                                        Skill finalSkill = skill;
                                        context.getSource().sendFeedback(
                                                () -> Text.literal("Set Skill of " + targetPlayer.getName().getString() + " to: " + finalSkill.name()),
                                                true
                                        );
                                        return 1;
                                    })
                            )
                    )
            );
        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("RandomizeAvatar")
                    .requires(source -> source.hasPermissionLevel(2))
                                    .executes(context -> {
                                        ModUtils.giveAvatarToRandomPlayer(context.getSource().getServer());
                                        return 1;
                                    })
            );
        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("RandomizeSkill")
                    .requires(source -> source.hasPermissionLevel(2))
                    .then(CommandManager.argument("target", EntityArgumentType.player())
                    .executes(context -> {
                        ModUtils.giveRandomSkill(EntityArgumentType.getPlayer(context, "target"));

                        return 1;
                    })
                    )
            );
        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("RandomizeAllSkills")
                    .requires(source -> source.hasPermissionLevel(2))
                            .executes(context -> {
                                for (PlayerEntity player : context.getSource().getServer().getPlayerManager().getPlayerList()) {
                                    ModUtils.giveRandomSkill(player);
                                }

                                return 1;
                            })
            );
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("get_mace_amount")
                    .requires(source -> source.hasPermissionLevel(2))
                    .executes(context -> {
                        MaceLimitData data = MaceLimitData.getServerState(context.getSource().getWorld());
                        int totalMaces = data.getCount();
                        context.getSource().sendFeedback(
                                () -> Text.literal("Total Maces Crafted: " + totalMaces),
                                false
                        );
                        return 1;
                    })
            );
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("avatar_version")
                    .executes(context -> {
                        PlayerEntity player = context.getSource().getPlayer();
                        if (player == null) {
                            return 0;
                        }
                        player.sendMessage(Text.literal("Avatar SMP Mod Version: " + J_AvatarSMP.VERSION), false);
                        return 1;
                    })
            );
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("test_random")
                    .requires(source -> source.hasPermissionLevel(2))
                            .then(CommandManager.argument("iterations", IntegerArgumentType.integer(1))
                    .executes(context -> {
                        if (!(context.getSource().getPlayer() instanceof ServerPlayerEntity)) {
                            return 0;
                        }
                        Skill tempskill = SKILL.get(context.getSource().getPlayer()).getSkill();
                        //create array to hold counts
                        int[] skillCounts = new int[Skill.values().length];
                        int iterations = IntegerArgumentType.getInteger(context, "iterations");
                        for (int i = 0; i < iterations; i++) {
                            ModUtils.giveRandomSkill(context.getSource().getPlayer());
                            Skill skill = SKILL.get(context.getSource().getPlayer()).getSkill();
                            skillCounts[skill.ordinal()]++;
                        }
                        //reset player skill
                        SKILL.get(context.getSource().getPlayer()).setSkill(tempskill);
                        //print results
                        PlayerEntity player = context.getSource().getPlayer();
                        player.sendMessage(Text.literal("Random Skill Assignment Results after " + iterations + " iterations:"), false);
                        for (Skill skill : Skill.values()) {
                            double percentage = (skillCounts[skill.ordinal()] / (double) iterations) * 100.0;
                            player.sendMessage(Text.literal(skill.name() + ": " + skillCounts[skill.ordinal()] + " (" + String.format("%.2f", percentage) + "%)"), false);
                        }
                        return 1;
                    })
                            )
            );
        });
        var booleans = List.of("enableMaceEnchantments", "enableEnderPearls", "enableSpeedEffect", "enableStrengthEffect", "enableSoulCrafting", "enableReisistanceFireResistance", "enableAvatarFireResistance", "avatarPostDeathTransfer", "enableAvatarPostDeathTransfer");
        var integers = List.of("maceLimit", "maceCooldown", "strengthDamage", "resistanceHealth", "resistanceLevel", "avatarDamage", "avatarHealth", "avatarResistanceLevel");
        var doubles = List.of("agilitySpeed", "agilityAttackSpeed", "agilityMiningSpeed", "agilityJumpStrength", "agilitySafeFallDistance", "agilityStepHeight", "agilityCobwebHorizontalSpeedMultiplier", "agilityCobwebVerticalSpeedMultiplier",
                "agilityMaxCobwebHorizontalSpeedMultiplier", "agilityMaxCobwebVerticalSpeedMultiplier", "avatarSpeed", "avatarAttackSpeed", "avatarMiningSpeed", "avatarJumpStrength", "avatarSafeFallDistance", "avatarStepHeight", "avatarCobwebHorizontalSpeedMultiplier",
                "avatarCobwebVerticalSpeedMultiplier", "avatarMaxCobwebHorizontalSpeedMultiplier", "avatarMaxCobwebVerticalSpeedMultiplier");
        var allKeys = Stream.of(booleans, integers, doubles)
                .flatMap(Collection::stream)
                .toList();

        registerInfoCommand("joostinfo");
        registerInfoCommand("joosting");
        registerInfoCommand("creditsjoost");
        registerInfoCommand("creditsbashmeg");
        registerInfoCommand("infojoost");
        registerInfoCommand("avatarcredits");
    }

    static private void registerInfoCommand(String commandName) {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal(commandName)
                    .executes(context -> {
                        PlayerEntity player = context.getSource().getPlayer();
                        info(player);
                        return 1;
                    })
            );
        });
    }

    static private void info(PlayerEntity player) {
        player.sendMessage(Text.literal("Mod Author: Bashmeg"), false);

        player.sendMessage(Text.literal("Bashmeg: ")
                        .append(Text.literal("https://www.youtube.com/@Bashmeg")
                                .styled(style -> style.withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://www.youtube.com/@Bashmeg")))
                                .formatted(Formatting.BLUE, Formatting.UNDERLINE)),
                false);

        player.sendMessage(Text.literal("Created For Joost Joe"), false);

        player.sendMessage(Text.literal("Joost Joe: ")
                        .append(Text.literal("https://www.youtube.com/@JoostJoe")
                                .styled(style -> style.withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://www.youtube.com/@JoostJoe")))
                                .formatted(Formatting.BLUE, Formatting.UNDERLINE)),
                false);

    }
}
