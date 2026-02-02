package net.nebulabyte.config;

// This class acts as the template for your JSON file
public class WorldConfig {
    // Define your settings here with default values
    public int maceLimit = 3;
    public int maceCooldown = 20*4;
    public boolean enableMaceEnchantments = false;
    public boolean enableEnderPearls = false;
    public boolean enableSpeedEffect = false;
    public boolean enableStrengthEffect = false;
    public boolean enableSoulCrafting = true;
    public boolean onlyAlivePlayersCanGetAvatar = true;
    public boolean enableNetheriteArmor = false;


    public String _comment_Skills = "All skill values are additive bonuses applied on top of base player stats. So for example +0.025 speed means base speed + 0.025";
    public double strengthDamage = 4;

    public double agilitySpeed = 0.032;
    public double agilityAttackSpeed = 0.2;
    public double agilityMiningSpeed = 0.4;
    public double agilityJumpStrength = 0.18;
    public double agilitySafeFallDistance = 10;
    public double agilityStepHeight = 0.4;

    public String _comment_AgilityCobweb = "Cobweb speed multipliers work by multiplying the default cobweb speed reduction. For example, default horizontal speed in cobwebs is 0.15x normal speed. A multiplier of 2.4 means new horizontal speed is 0.25 * 2.4 = 0.6 normal speed.";
    public double agilityCobwebHorizontalSpeedMultiplier = 2.4;
    public double agilityCobwebVerticalSpeedMultiplier = 8.0;
    public String _comment_AgilityMaxCobweb = "These settings cap the maximum speed a player can have in cobwebs. 1 - normal player speed. It is used to prevent accidental ability to go faster in cobwebs than not in cobwebs.";
    public double agilityMaxCobwebHorizontalSpeedMultiplier = 1;
    public double agilityMaxCobwebVerticalSpeedMultiplier = 1;

    public int resistanceHealth = 12;
    public int resistanceLevel = 1;
    public boolean enableResistanceFireResistance = true;

    public boolean avatarPostDeathTransfer = true;
    public int avatarDamage = 4;
    public double avatarSpeed = 0.032;
    public double avatarAttackSpeed = 0.2;
    public double avatarMiningSpeed = 0.4;
    public double avatarJumpStrength = 0.18;
    public double avatarSafeFallDistance = 5;
    public double avatarStepHeight = 0;
    public String _comment_AvatarCobweb = "Cobweb speed multipliers work by multiplying the default cobweb speed reduction. For example, default horizontal speed in cobwebs is 0.15x normal speed. A multiplier of 2.4 means new horizontal speed is 0.25 * 2.4 = 0.6 normal speed.";
    public double avatarCobwebHorizontalSpeedMultiplier = 1;
    public double avatarCobwebVerticalSpeedMultiplier = 1;
    public double avatarMaxCobwebHorizontalSpeedMultiplier = 1;
    public double avatarMaxCobwebVerticalSpeedMultiplier = 1;
    public int avatarHealth = 12;
    public int avatarResistanceLevel = 1;
    public boolean enableAvatarFireResistance = true;



    // A static instance to access values globally
    private static WorldConfig INSTANCE = new WorldConfig();

    public static WorldConfig get() {
        return INSTANCE;
    }

    public static void setInstance(WorldConfig config) {
        INSTANCE = config;
    }
}