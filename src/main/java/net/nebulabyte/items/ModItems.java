package net.nebulabyte.items;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.function.Function;

import static net.nebulabyte.J_AvatarSMP.MOD_ID;

public class ModItems {


    public static final Item SOUL_ITEM = register(
            "soul",
            SoulItem::new,
            new Item.Settings().fireproof()
    );


//    public static final Item DEATH_SCYTHE = Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "death_scythe"), new DeathScythe(new Item.Settings().sword(ToolMaterial.NETHERITE, 10, -3)));
public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
    // 1. Create the Identifier (Identifier.of works in 1.21.1)
    Identifier id = Identifier.of(MOD_ID, name);

    // 2. Create the item.
    // In 1.21.1, you do NOT attach the registryKey to the settings.
    Item item = itemFactory.apply(settings);

    // 3. Register the item using the Identifier.
    Registry.register(Registries.ITEM, id, item);

    return item;
}
//public static final Item EXAMPLE_SWORD = register(Item::new, new Item.Settings().sword(ToolMaterial.NETHERITE, 10, -3));

    public static void registerItems() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(content -> {
            content.add(ModItems.SOUL_ITEM);
        });
//        Registry.register(Registries.ITEM, Identifier.of("raith", "aboba_sword"), EXAMPLE_SWORD);
    }
}
