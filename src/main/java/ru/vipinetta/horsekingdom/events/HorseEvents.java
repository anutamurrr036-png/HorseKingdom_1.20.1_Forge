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
        String report = "§6Horse Kingdom\n"
                + "§fПорода: §e" + genes.breed.russianName() + "\n"
                + "§fЧистота: §e" + percent(genes.purity) + "%\n"
                + "§fСкорость: §e" + percent(genes.speed) + "/100\n"
                + "§fВыносливость: §e" + percent(genes.stamina) + "/100\n"
                + "§fСила: §e" + percent(genes.strength) + "/100\n"
                + "§fПрыжок: §e" + percent(genes.jump) + "/100\n"
                + "§fГен окраса: §e" + (genes.coatGene + 1);

        event.getEntity().displayClientMessage(Component.literal(report), false);
        event.setCanceled(true);
    }

    private static int percent(double value) {
        return (int) Math.round(value * 100.0);
    }
}
