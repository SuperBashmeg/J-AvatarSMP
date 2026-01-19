package net.nebulabyte.mixin;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.nebulabyte.config.WorldConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Enchantment.class)
public class EnchantmentValidityMixin {

    /**
     * Intercepts the check for "Can this specific enchantment go on this item?"
     * We force it to return FALSE if the item is a Mace.
     */
    @Inject(method = "isAcceptableItem", at = @At("HEAD"), cancellable = true)
    private void preventMaceEnchanting(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        // If the target item is a Mace
        if (stack.isOf(Items.MACE) && !WorldConfig.get().enableMaceEnchantments) {
            // Tell the game: "No, this enchantment is not compatible with this item."
            cir.setReturnValue(false);
        }
    }
}