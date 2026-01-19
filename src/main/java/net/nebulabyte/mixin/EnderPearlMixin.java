package net.nebulabyte.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.block.CobwebBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.nebulabyte.Skill;
import net.nebulabyte.config.WorldConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static net.nebulabyte.components.MyComponents.SKILL;

@Mixin(EnderPearlEntity.class)
public class EnderPearlMixin {
    @Inject(at = @At("HEAD"), method = "onCollision", cancellable = true)
    protected void onCollision(HitResult hitResult, CallbackInfo ci) {
        if (!WorldConfig.get().enableEnderPearls) ci.cancel();

    }
}