package net.nebulabyte.mixin;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.nebulabyte.config.WorldConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.nebulabyte.components.MyComponents.SKILL;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    // This method is called by Milk, Totems, and some commands
    @Inject(method = "clearStatusEffects", at = @At("TAIL"))
    private void restorePermaEffects(CallbackInfoReturnable<Boolean> info) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (entity instanceof PlayerEntity) {
            SKILL.get(entity).update_attributes_based_on_skill();
        }

    }


    @Inject(method = "canHaveStatusEffect", at = @At("HEAD"), cancellable = true)
    private void preventStatusEffect(StatusEffectInstance effect, CallbackInfoReturnable<Boolean> cir) {
        // Cast 'this' to LivingEntity to check instance types
        LivingEntity entity = (LivingEntity) (Object) this;

        // Check if the entity is a Player
        if (entity instanceof PlayerEntity) {

            if (!WorldConfig.get().enableStrengthEffect && effect.getEffectType() == StatusEffects.STRENGTH) {
                cir.setReturnValue(false); // Return false to block the effect
            }

            if (!WorldConfig.get().enableSpeedEffect && effect.getEffectType() == StatusEffects.SPEED) {
                cir.setReturnValue(false);
            }
        }
    }
}
