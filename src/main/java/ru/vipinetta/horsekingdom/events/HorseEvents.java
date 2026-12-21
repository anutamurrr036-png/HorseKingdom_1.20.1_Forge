package ru.vipinetta.horsekingdom.events;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraftforge.event.entity.living.BabyEntitySpawnEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.vipinetta.horsekingdom.HorseKingdom;
import ru.vipinetta.horsekingdom.genetics.HorseGenes;
import ru.vipinetta.horsekingdom.registry.ModItems;

@Mod.EventBusSubscriber(modid = HorseKingdom.MOD_ID)
public final class HorseEvents {
    private HorseEvents() {}

    @SubscribeEvent
    public static void onBabySpawn(BabyEntitySpawnEvent event) {
        if (event.getParentA() instanceof AbstractHorse parentA
                && event.getParentB() instanceof AbstractHorse parentB
                && event.getChild() instanceof AbstractHorse child) {
            HorseGenes.inherit(parentA, parentB).save(child);
        }
    }

    @SubscribeEvent
    public static void onHorseInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getLevel().isClientSide()) return;
        if (!(event.getTarget() instanceof AbstractHorse horse)) return;
        if (!event.getItemStack().is(ModItems.GENETICS_JOURNAL.get())) return;

        HorseGenes genes = HorseGenes.get(horse);
        String report = "§6§lHORSE KINGDOM §7| Племенная книга\n"
                + "§fПорода: §e" + genes.breed.russianName() + "\n"
                + "§fЧистота породы: §d" + percent(genes.purity) + "%\n"
                + "§fСкорость: §b" + percent(genes.speed) + "/100\n"
                + "§fВыносливость: §b" + percent(genes.stamina) + "/100\n"
                + "§fСила: §b" + percent(genes.strength) + "/100\n"
                + "§fПрыжок: §b" + percent(genes.jump) + "/100\n"
                + "§fТемперамент: §b" + percent(genes.temperament) + "/100\n"
                + "§fПлодовитость: §b" + percent(genes.fertility) + "/100\n"
                + "§fГен окраса: §e" + (genes.coatGene + 1);

        event.getEntity().displayClientMessage(Component.literal(report), false);
        event.setCanceled(true);
    }

    private static int percent(double value) {
        return (int) Math.round(value * 100.0);
    }
}
