package com.example.onepiecenomi.registry;
import com.example.onepiecenomi.item.HitoHitoItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("onepiecenomi");
    public static final DeferredItem<Item> HITO_HITO_NO_MI = ITEMS.registerItem(
        "hito_hito_no_mi",
        HitoHitoItem::new,
        new Item.Properties().food(
            new FoodProperties.Builder()
                .nutrition(4)
                .saturationModifier(0.3f)
                .alwaysEdible()
                .build()
        )
    );
    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
