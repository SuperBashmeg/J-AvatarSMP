package net.nebulabyte.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.nebulabyte.MaceLimitData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CraftingResultSlot.class)
public class CraftingResultSlotMixin {

    @Shadow
    @Final
    private PlayerEntity player;

    /*@Inject(method = "onTakeItem", at = @At("HEAD"))
    private void onCraftMace(PlayerEntity player, ItemStack stack, CallbackInfo ci) {
        if (player.getWorld().isClient) return;

        // Check if the item crafted is a Mace
        if (stack.getItem() == Items.MACE) {
            if (player instanceof ServerPlayerEntity serverPlayer) {
                ServerWorld world = serverPlayer.getServerWorld();
                MaceLimitData data = MaceLimitData.getServerState(world);

                // Increment the counter
                data.incrementMaceCount();

                // Optional: Send message to player
                // player.sendMessage(Text.of("Mace crafted! Total: " + data.getCount() + "/3"), false);
            }
        }
    }*/

    @Inject(method = "onCrafted(Lnet/minecraft/item/ItemStack;I)V", at = @At("HEAD"))
    private void onCraftMace(ItemStack stack, int amount, CallbackInfo ci) {
        if (player.getWorld().isClient) return;
        // Check if the item crafted is a Mace
        if (stack.getItem() == Items.MACE) {
            ServerWorld world = ((ServerWorld) player.getWorld());
            MaceLimitData data = MaceLimitData.getServerState(world);
            data.incrementMaceCount(amount);
        }
    }
}
