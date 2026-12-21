package ru.vipinetta.horsekingdom.registry;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.vipinetta.horsekingdom.HorseKingdom;
import ru.vipinetta.horsekingdom.item.GeneticsJournalItem;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, HorseKingdom.MOD_ID);

    public static final RegistryObject<Item> GENETICS_JOURNAL = ITEMS.register(
            "genetics_journal",
            () -> new GeneticsJournalItem(new Item.Properties().stacksTo(1))
    );

    private ModItems() {}

    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
    }
}
