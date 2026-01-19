package net.nebulabyte.utils;

import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class PlayerAttributeUtils {

    public static EntityAttributeInstance getHealthAttribute(ServerPlayerEntity player) {
        return player.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
    }

    public static EntityAttributeInstance getAttackDamageAttribute(ServerPlayerEntity player) {
        return player.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE);
    }

    public static EntityAttributeInstance getMovementSpeedAttribute(ServerPlayerEntity player) {
        return player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
    }

    public static EntityAttributeInstance getAttackSpeedAttribute(ServerPlayerEntity player) {
        return player.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_SPEED);
    }

    public static EntityAttributeInstance getBlockBreakingSpeedAttribute(ServerPlayerEntity player) {
        return player.getAttributeInstance(EntityAttributes.PLAYER_BLOCK_BREAK_SPEED);
    }

    public static EntityAttributeInstance getJumpStrength(ServerPlayerEntity player) {
        return player.getAttributeInstance(EntityAttributes.GENERIC_JUMP_STRENGTH);
    }

    public static EntityAttributeInstance getSafeFallDistance(ServerPlayerEntity player) {
        return player.getAttributeInstance(EntityAttributes.GENERIC_SAFE_FALL_DISTANCE);
    }

    public static EntityAttributeInstance getStepHeight(ServerPlayerEntity player) {
        return player.getAttributeInstance(EntityAttributes.GENERIC_STEP_HEIGHT);
    }

    public static void setAttribute(ServerPlayerEntity player, double attribute_amount, EntityAttributeInstance attribute) {
//        var attribute = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);

        if (attribute == null) return;


        attribute.setBaseValue(attribute_amount);
    }

    public static void addAttribute(ServerPlayerEntity player, double amount, EntityAttributeInstance attribute) {
//        var attribute = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);

        if (attribute == null) return;

        double newValue = attribute.getBaseValue() + amount;

        attribute.setBaseValue(newValue);
    }

    public static void subtractAttribute(ServerPlayerEntity player, double amount, EntityAttributeInstance attribute) {
//        var attribute = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);

        if (attribute == null) return;

        double newValue = attribute.getBaseValue() - amount;

        attribute.setBaseValue(newValue);
    }

}

