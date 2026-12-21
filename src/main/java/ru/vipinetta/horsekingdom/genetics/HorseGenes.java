package ru.vipinetta.horsekingdom.genetics;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.animal.horse.AbstractHorse;

import java.util.Random;

/**
 * Генетический профиль конкретной лошади. Все значения характеристик
 * нормализованы в диапазоне 0.05..1.0 и сохраняются в PersistentData.
 */
public final class HorseGenes {
    private static final String ROOT_KEY = "HorseKingdomGenes";

    public final HorseBreed breed;
    public final double purity;
    public final double speed;
    public final double stamina;
    public final double strength;
    public final double jump;
    public final double temperament;
    public final double fertility;
    public final int coatGene;

    public HorseGenes(HorseBreed breed, double purity, double speed,
                      double stamina, double strength, double jump,
                      double temperament, double fertility, int coatGene) {
        this.breed = breed;
        this.purity = clamp(purity);
        this.speed = clamp(speed);
        this.stamina = clamp(stamina);
        this.strength = clamp(strength);
        this.jump = clamp(jump);
        this.temperament = clamp(temperament);
        this.fertility = clamp(fertility);
        this.coatGene = Math.max(0, Math.min(6, coatGene));
    }

    private static double clamp(double value) {
        return Math.max(0.05, Math.min(1.0, value));
    }

    public static HorseGenes createRandom() {
        Random random = new Random();
        HorseBreed breed = HorseBreed.random();
        return new HorseGenes(
                breed,
                0.72 + random.nextDouble() * 0.28,
                0.35 + random.nextDouble() * 0.55,
                0.35 + random.nextDouble() * 0.55,
                0.25 + random.nextDouble() * 0.65,
                0.30 + random.nextDouble() * 0.60,
                0.25 + random.nextDouble() * 0.70,
                0.40 + random.nextDouble() * 0.55,
                random.nextInt(7)
        );
    }

    public static HorseGenes get(AbstractHorse horse) {
        CompoundTag persistent = horse.getPersistentData();
        if (!persistent.contains(ROOT_KEY, CompoundTag.TAG_COMPOUND)) {
            HorseGenes generated = createRandom();
            generated.save(horse);
            return generated;
        }

        CompoundTag tag = persistent.getCompound(ROOT_KEY);
        return new HorseGenes(
                HorseBreed.byId(tag.getString("Breed")),
                tag.getDouble("Purity"),
                tag.getDouble("Speed"),
                tag.getDouble("Stamina"),
                tag.getDouble("Strength"),
                tag.getDouble("Jump"),
                tag.contains("Temperament") ? tag.getDouble("Temperament") : 0.5,
                tag.contains("Fertility") ? tag.getDouble("Fertility") : 0.5,
                tag.getInt("Coat")
        );
    }

    public void save(AbstractHorse horse) {
        CompoundTag tag = new CompoundTag();
        tag.putString("Breed", breed.id());
        tag.putDouble("Purity", purity);
        tag.putDouble("Speed", speed);
        tag.putDouble("Stamina", stamina);
        tag.putDouble("Strength", strength);
        tag.putDouble("Jump", jump);
        tag.putDouble("Temperament", temperament);
        tag.putDouble("Fertility", fertility);
        tag.putInt("Coat", coatGene);
        horse.getPersistentData().put(ROOT_KEY, tag);
    }

    public static HorseGenes inherit(AbstractHorse parentA, AbstractHorse parentB) {
        HorseGenes a = get(parentA);
        HorseGenes b = get(parentB);
        Random random = new Random();

        boolean sameBreed = a.breed == b.breed && a.breed != HorseBreed.MIXED;
        HorseBreed childBreed = sameBreed ? a.breed : HorseBreed.MIXED;
        double childPurity = sameBreed
                ? Math.min(1.0, (a.purity + b.purity) / 2.0 + 0.025)
                : Math.max(0.05, (a.purity + b.purity) / 4.0);

        return new HorseGenes(
                childBreed,
                childPurity,
                mutate((a.speed + b.speed) / 2.0, random),
                mutate((a.stamina + b.stamina) / 2.0, random),
                mutate((a.strength + b.strength) / 2.0, random),
                mutate((a.jump + b.jump) / 2.0, random),
                mutate((a.temperament + b.temperament) / 2.0, random),
                mutate((a.fertility + b.fertility) / 2.0, random),
                random.nextBoolean() ? a.coatGene : b.coatGene
        );
    }

    private static double mutate(double value, Random random) {
        return clamp(value + (random.nextDouble() - 0.5) * 0.10);
    }
}
