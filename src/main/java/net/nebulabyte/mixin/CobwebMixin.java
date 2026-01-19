package net.nebulabyte.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.block.CobwebBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.nebulabyte.Skill;
import net.nebulabyte.config.WorldConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.lang.Math;

import static net.nebulabyte.components.MyComponents.SKILL;

@Mixin(CobwebBlock.class)
public class CobwebMixin {
	@Inject(at = @At("HEAD"), method = "onEntityCollision", cancellable = true)
	private void init(BlockState state, World world, BlockPos pos, Entity entity, CallbackInfo ci) {
		if (entity instanceof PlayerEntity player) {
            if (SKILL.get(player).getSkill() == Skill.Agility) {
                Vec3d vec3d = new Vec3d(Math.min(0.25* WorldConfig.get().agilityCobwebHorizontalSpeedMultiplier,
                       0.25* WorldConfig.get().agilityMaxCobwebHorizontalSpeedMultiplier),
                        Math.min(0.25* WorldConfig.get().agilityCobwebVerticalSpeedMultiplier,
                                WorldConfig.get().agilityMaxCobwebVerticalSpeedMultiplier),
                        Math.min(0.25* WorldConfig.get().agilityCobwebHorizontalSpeedMultiplier,
                                0.25* WorldConfig.get().agilityMaxCobwebHorizontalSpeedMultiplier));
                entity.slowMovement(state, vec3d);
                ci.cancel();
            }
            else if (SKILL.get(player).getSkill() == Skill.Avatar) {
                Vec3d vec3d = new Vec3d(Math.min(0.25* WorldConfig.get().avatarCobwebHorizontalSpeedMultiplier,
                        0.25* WorldConfig.get().avatarMaxCobwebHorizontalSpeedMultiplier),
                        Math.min(0.25* WorldConfig.get().avatarCobwebVerticalSpeedMultiplier,
                                WorldConfig.get().avatarMaxCobwebVerticalSpeedMultiplier),
                        Math.min(0.25* WorldConfig.get().avatarCobwebHorizontalSpeedMultiplier,
                                0.25* WorldConfig.get().avatarMaxCobwebHorizontalSpeedMultiplier));
                entity.slowMovement(state, vec3d);
                ci.cancel();
            }
        }
	}
}