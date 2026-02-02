package net.nebulabyte.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.SmithingScreenHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import net.nebulabyte.MaceLimitData;
import net.nebulabyte.config.WorldConfig;
import net.nebulabyte.items.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//else if (!WorldConfig.get().enableNetheriteArmor) {
//            if (output.getItem() == Items.NETHERITE_HELMET ||
//            output.getItem() == Items.NETHERITE_CHESTPLATE ||
//            output.getItem() == Items.NETHERITE_LEGGINGS ||
//            output.getItem() == Items.NETHERITE_BOOTS) {
//                resultInventory.setStack(0, ItemStack.EMPTY);
//            }
//        }
@Mixin(SmithingScreenHandler.class)
public class SmithingScreenHandlerMixin {
    @Inject(method = "updateResult", at = @At("RETURN"))
    private static void removeNetherite(CallbackInfo ci) {


    }
}
