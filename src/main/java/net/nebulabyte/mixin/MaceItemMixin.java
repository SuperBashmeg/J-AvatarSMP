package net.nebulabyte.mixin;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(MaceItem.class)
public class MaceItemMixin {
    @Inject(method = "<init>", at = @At("HEAD"))
    private static void makeMaceUnbreakable(Item.Settings settings,  CallbackInfo ci) {
        settings.fireproof().component(DataComponentTypes.UNBREAKABLE, new net.minecraft.component.type.UnbreakableComponent(true));
    }

    @ModifyConstant(
            method = "createAttributeModifiers()Lnet/minecraft/component/type/AttributeModifiersComponent;",
            constant = @Constant(doubleValue = 5.0)
    )
    private static double hookAttackDamage(double constant) {
        // We target 5.0 as a double because EntityAttributeModifier
        // takes a double for the amount.
        return 10.0;
    }
}