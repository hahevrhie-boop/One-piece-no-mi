package com.example.onepiecenomi;

import com.example.onepiecenomi.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(OnePieceMod.MOD_ID)
public class OnePieceMod {
    public static final String MOD_ID = "onepiecenomi";

    public OnePieceMod(IEventBus bus) {
        ModItems.register(bus);
    }
}
