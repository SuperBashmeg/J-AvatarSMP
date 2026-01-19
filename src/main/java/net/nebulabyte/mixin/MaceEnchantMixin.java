package net.nebulabyte.mixin;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.nebulabyte.config.WorldConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class MaceEnchantMixin {

    @Inject(method = "isEnchantable", at = @At("HEAD"), cancellable = true)
    private void disableMaceEnchanting(CallbackInfoReturnable<Boolean> cir) {
        // Check if the item held in this stack is the Mace
        if (((ItemStack) (Object) this).isOf(Items.MACE) && !WorldConfig.get().enableMaceEnchantments) {
            // Force the game to think it is not enchantable
            cir.setReturnValue(false);
        }
    }
}