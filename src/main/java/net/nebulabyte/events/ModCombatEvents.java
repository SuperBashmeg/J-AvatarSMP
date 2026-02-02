package net.nebulabyte.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.nebulabyte.J_AvatarSMP;
import net.nebulabyte.Skill;
import net.nebulabyte.config.WorldConfig;
import net.nebulabyte.utils.ModUtils;

import static net.nebulabyte.components.MyComponents.SKILL;

public class ModCombatEvents {
    public static void register() {
            ServerLivingEntityEvents.ALLOW_DAMAGE.register(
                    (LivingEntity target, DamageSource source, float base) -> {
                        if (source.getAttacker() instanceof ServerPlayerEntity attacker && attacker.getMainHandStack().getItem() == Items.MACE) {
                            if (attacker.getItemCooldownManager().isCoolingDown(attacker.getMainHandStack().getItem())) {
                                return false;
                            }
                        }
                        return true;
                    }
            );
        ServerLivingEntityEvents.AFTER_DAMAGE.register(
                (LivingEntity target, DamageSource source, float base, float dealt, boolean blocked) -> {

//                    if (!(source.getAttacker() instanceof PlayerEntity player)) return;
                    // 1. Get the attacker as a generic Entity first
                    Entity rawAttacker = source.getAttacker();

                    // 2. Safely check if it is a LivingEntity (and not null)
                    if (!(rawAttacker instanceof LivingEntity)) {
                        return; // Exit if the attacker isn't living (e.g., an arrow, potion, or null)
                    }

                    // 3. Now it is safe to cast
                    LivingEntity attacker = (LivingEntity) rawAttacker;
                    //check if attacker exist
                    ItemStack stack = attacker.getMainHandStack();
                    if (stack.getItem() == Items.MACE) {
                        if (!blocked && dealt > 1 && attacker instanceof PlayerEntity player_attacker) {
                            J_AvatarSMP.LOGGER.info("Applying mace cooldown");
                            player_attacker.getItemCooldownManager().set(stack.getItem(), WorldConfig.get().maceCooldown);
                        }
                    }
                }
        );

        ServerLivingEntityEvents.AFTER_DEATH.register((LivingEntity entity,DamageSource damageSource) ->
        {
            if (entity instanceof PlayerEntity victim) {
                if (SKILL.get(victim).getSkill() == Skill.Avatar && WorldConfig.get().avatarPostDeathTransfer) {
                    ModUtils.giveRandomSkill(victim);
                    ModUtils.giveAvatarToRandomPlayer(victim.getServer());
                }
            }
        });

    }
}
