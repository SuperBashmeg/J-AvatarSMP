package net.nebulabyte.mixin;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Items.class)
public class MaceItemMixin {
    @ModifyArg(
            method = "<clinit>", // This means "Static Initializer" (where items are registered)
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/item/MaceItem;<init>(Lnet/minecraft/item/Item$Settings;)V" // Target the Mace constructor
            )
    )
    private static Item.Settings makeMaceUnbreakable(Item.Settings settings) {
        return settings.fireproof().component(net.minecraft.component.DataComponentTypes.UNBREAKABLE, new net.minecraft.component.type.UnbreakableComponent(true));
    }
}
