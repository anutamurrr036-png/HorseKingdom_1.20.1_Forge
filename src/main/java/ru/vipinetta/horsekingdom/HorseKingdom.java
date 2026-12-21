package ru.vipinetta.horsekingdom;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import ru.vipinetta.horsekingdom.registry.ModCreativeTabs;
import ru.vipinetta.horsekingdom.registry.ModItems;

@Mod(HorseKingdom.MOD_ID)
public class HorseKingdom {
    public static final String MOD_ID = "horsekingdom";

    public HorseKingdom() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(modBus);
        ModCreativeTabs.register(modBus);
    }
}
