package com.example.onepiecenomi.registry;
import com.example.onepiecenomi.item.HitoHitoItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, "onepiecenomi");
    public static final DeferredItem<Item> HITO_HITO_NO_MI = ITEMS.register("hito_hito_no_mi", () ->
        new HitoHitoItem(new Item.Properties().food(
            new FoodProperties.Builder()
                .nutrition(4)
                .saturationModifier(0.3f)
                .alwaysEdible()
                .build()
        ))
    );
    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
