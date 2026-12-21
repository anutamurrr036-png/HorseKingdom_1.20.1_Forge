package ru.vipinetta.horsekingdom.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ru.vipinetta.horsekingdom.HorseKingdom;

public final class ModCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HorseKingdom.MOD_ID);

    public static final RegistryObject<CreativeModeTab> HORSE_KINGDOM = TABS.register(
            "horse_kingdom",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.horsekingdom"))
                    .icon(() -> new ItemStack(ModItems.GENETICS_JOURNAL.get()))
                    .displayItems((parameters, output) ->
                            output.accept(ModItems.GENETICS_JOURNAL.get()))
                    .build()
    );

    private ModCreativeTabs() {}

    public static void register(IEventBus modBus) {
        TABS.register(modBus);
    }
}
