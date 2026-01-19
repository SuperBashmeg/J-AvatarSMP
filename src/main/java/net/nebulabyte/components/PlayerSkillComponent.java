package net.nebulabyte.components;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.network.ServerPlayerEntity;
import net.nebulabyte.Skill;
import net.nebulabyte.config.WorldConfig;
import net.nebulabyte.utils.PlayerAttributeUtils;

import static net.nebulabyte.components.MyComponents.SKILL;

public class PlayerSkillComponent implements SkillComponent {


    private final PlayerEntity provider;
    private Skill skill = Skill.None;


    public PlayerSkillComponent(PlayerEntity provider) {
        this.provider = provider;
    }
    @Override
    public Skill getSkill() {
        return this.skill;
    }

    @Override
    public void setSkill(Skill skill) {
        this.skill = skill;
        update_attributes_based_on_skill();
        SKILL.sync(this.provider);
    }
    public static final double base_movement_speed = 0.10000000149011612;
    public static final double base_attack_speed = 4.0;
    public static final int base_health = 20;
    public static final double base_mining_speed = 1.0;
    public static final double base_attack_damage = 1;
    public static final double base_jump_strength = 0.41999998688697815;
    public static final double base_safe_fall_distance = 3.0;
    public static final double base_step_height = 0.6;

    public void update_attributes_based_on_skill() {
        PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_attack_damage, PlayerAttributeUtils.getAttackDamageAttribute((ServerPlayerEntity) provider));
        PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_movement_speed, PlayerAttributeUtils.getMovementSpeedAttribute((ServerPlayerEntity) provider));
        PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_attack_speed, PlayerAttributeUtils.getAttackSpeedAttribute((ServerPlayerEntity) provider));
        PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_mining_speed, PlayerAttributeUtils.getBlockBreakingSpeedAttribute((ServerPlayerEntity) provider));
        PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_jump_strength, PlayerAttributeUtils.getJumpStrength((ServerPlayerEntity) provider));
        PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_health, PlayerAttributeUtils.getHealthAttribute((ServerPlayerEntity) provider));
        PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_safe_fall_distance, PlayerAttributeUtils.getSafeFallDistance((ServerPlayerEntity) provider));
        PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_step_height, PlayerAttributeUtils.getStepHeight((ServerPlayerEntity) provider));
        provider.removeStatusEffect(StatusEffects.RESISTANCE);
        provider.removeStatusEffect(StatusEffects.FIRE_RESISTANCE);
        if (skill == Skill.Strength) {
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_attack_damage+WorldConfig.get().strengthDamage, PlayerAttributeUtils.getAttackDamageAttribute((ServerPlayerEntity) provider));
        }
        else if (skill == Skill.Agility) {
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_movement_speed+WorldConfig.get().agilitySpeed, PlayerAttributeUtils.getMovementSpeedAttribute((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_attack_speed+WorldConfig.get().agilityAttackSpeed, PlayerAttributeUtils.getAttackSpeedAttribute((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_mining_speed+WorldConfig.get().agilityMiningSpeed, PlayerAttributeUtils.getBlockBreakingSpeedAttribute((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_jump_strength+WorldConfig.get().agilityJumpStrength, PlayerAttributeUtils.getJumpStrength((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_safe_fall_distance+WorldConfig.get().agilitySafeFallDistance, PlayerAttributeUtils.getSafeFallDistance((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_step_height+WorldConfig.get().agilityStepHeight, PlayerAttributeUtils.getStepHeight((ServerPlayerEntity) provider));
        }
        else if (skill == Skill.Resistance) {
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_health+WorldConfig.get().resistanceHealth, PlayerAttributeUtils.getHealthAttribute((ServerPlayerEntity) provider));
            provider.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, -1, WorldConfig.get().resistanceLevel-1, false, false));
            if (WorldConfig.get().enableResistanceFireResistance) provider.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, -1, 0, false, false));
        }
        else if (skill == Skill.Avatar) {
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_attack_damage+WorldConfig.get().avatarDamage, PlayerAttributeUtils.getAttackDamageAttribute((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_movement_speed+WorldConfig.get().avatarSpeed, PlayerAttributeUtils.getMovementSpeedAttribute((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_attack_speed+WorldConfig.get().avatarAttackSpeed, PlayerAttributeUtils.getAttackSpeedAttribute((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_health+WorldConfig.get().avatarHealth, PlayerAttributeUtils.getHealthAttribute((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_jump_strength+WorldConfig.get().avatarJumpStrength, PlayerAttributeUtils.getJumpStrength((ServerPlayerEntity) provider));
            provider.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, -1, WorldConfig.get().avatarResistanceLevel-1, false, false));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_safe_fall_distance+WorldConfig.get().avatarSafeFallDistance, PlayerAttributeUtils.getSafeFallDistance((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_mining_speed+WorldConfig.get().avatarMiningSpeed, PlayerAttributeUtils.getBlockBreakingSpeedAttribute((ServerPlayerEntity) provider));
            PlayerAttributeUtils.setAttribute((ServerPlayerEntity)provider, base_step_height+WorldConfig.get().avatarStepHeight, PlayerAttributeUtils.getStepHeight((ServerPlayerEntity) provider));
            if (WorldConfig.get().enableAvatarFireResistance) provider.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, -1, 0, false, false));
        }
    }

    @Override
    public void readFromNbt(NbtCompound tag, RegistryWrapper.WrapperLookup wrapperLookup) {
        this.skill = Skill.valueOf(tag.getString("Skill"));
    }

    @Override
    public void writeToNbt(NbtCompound tag, RegistryWrapper.WrapperLookup wrapperLookup) {
        tag.putString("Skill", this.skill.name());
    }
}
