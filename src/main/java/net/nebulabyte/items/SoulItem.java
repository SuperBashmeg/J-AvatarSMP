package net.nebulabyte.items;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import net.nebulabyte.utils.ModUtils;


public class SoulItem extends Item {
    public SoulItem(Settings settings) {
        super(settings);
    }

     @Override
     public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
         if (world.isClient()) {
             return TypedActionResult.pass(user.getStackInHand(hand));
         }
         ItemStack stack = user.getStackInHand(hand);
         stack.decrement(1);
         ModUtils.giveRandomSkill(user);
         return TypedActionResult.success(stack);
     }
}