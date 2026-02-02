package net.nebulabyte.mixin;

import com.google.gson.JsonElement;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;
import net.nebulabyte.config.WorldConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Map;

@Mixin(RecipeManager.class)
public class RecipeManagerMixin {

    @Inject(method = "apply", at = @At("TAIL"))
    protected void onApply(Map<Identifier, JsonElement> map, ResourceManager resourceManager, Profiler profiler, CallbackInfo ci) {
        // Only run if the config says Netherite armor is disabled
        if (!WorldConfig.get().enableNetheriteArmor) {
            // List of specific netherite armor recipe IDs to remove
            List<String> armorRecipes = List.of(
                    "netherite_helmet_smithing",
                    "netherite_chestplate_smithing",
                    "netherite_leggings_smithing",
                    "netherite_boots_smithing"
            );

            // Remove them from the map so the server never loads them
            armorRecipes.forEach(name -> map.remove(Identifier.of("minecraft", name)));

            System.out.println("Netherite armor crafting has been disabled via Config.");
        }
    }
}