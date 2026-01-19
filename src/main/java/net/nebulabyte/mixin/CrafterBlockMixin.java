package net.nebulabyte.mixin;

import net.minecraft.block.CrafterBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.CrafterBlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.Optional;

@Mixin(CrafterBlock.class)
public class CrafterBlockMixin {

    @ModifyVariable(
            method = "craft",
            at = @At(value = "STORE"),
            ordinal = 0 // The first time an ItemStack is stored in this method
    )
    private ItemStack interceptCraftResult(ItemStack originalStack) {
        // If the recipe result is a Mace, return EMPTY instead.
        if (originalStack.getItem() == Items.MACE) {
            return ItemStack.EMPTY;
        }

        // Otherwise, let the craft proceed as normal
        return originalStack;
    }
}