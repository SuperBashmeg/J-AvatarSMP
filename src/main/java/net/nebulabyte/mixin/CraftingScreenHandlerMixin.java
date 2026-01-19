package net.nebulabyte.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.CraftingInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import net.nebulabyte.MaceLimitData;
import net.nebulabyte.config.WorldConfig;
import net.nebulabyte.items.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CraftingScreenHandler.class)
public class CraftingScreenHandlerMixin {
    @Inject(method = "updateResult", at = @At("RETURN"))
    private static void limitMaceCrafting(ScreenHandler handler, World world, PlayerEntity player, RecipeInputInventory craftingInventory, CraftingResultInventory resultInventory, RecipeEntry<CraftingRecipe> recipe, CallbackInfo ci) {
        if (world.isClient) return;

        ItemStack output = resultInventory.getStack(0);

        // Check if the output is a Mace
        if (output.getItem() == Items.MACE) {
            ServerWorld serverWorld = (ServerWorld) world;
            MaceLimitData data = MaceLimitData.getServerState(serverWorld);

            // If limit is reached, clear the result slot so they can't take it
            if (data.isLimitReached()) {
                resultInventory.setStack(0, ItemStack.EMPTY);
            }
        }
        if (output.getItem() == ModItems.SOUL_ITEM) {
            // If limit is reached, clear the result slot so they can't take it
            if (WorldConfig.get().enableSoulCrafting) {
                resultInventory.setStack(0, ItemStack.EMPTY);
            }
        }
    }
}