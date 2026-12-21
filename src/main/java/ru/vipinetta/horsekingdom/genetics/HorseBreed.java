package ru.vipinetta.horsekingdom.genetics;

/**
 * Игровые породные линии и базовые параметры их будущего рендера.
 * Масштаб и визуальные признаки используются клиентской моделью породы.
 */
public enum HorseBreed {
    FRIESIAN("Фризская", "friesian", 1.04F, ManeStyle.LONG, false, "black"),
    SHIRE("Шайрская", "shire", 1.20F, ManeStyle.THICK, true, "bay"),
    ARABIAN("Арабская", "arabian", 0.94F, ManeStyle.FINE, false, "grey"),
    MUSTANG("Мустанг", "mustang", 0.98F, ManeStyle.WILD, false, "varied"),
    ANDALUSIAN("Андалузская", "andalusian", 1.00F, ManeStyle.FULL, false, "grey"),
    AKHAL_TEKE("Ахалтекинская", "akhal_teke", 1.02F, ManeStyle.FINE, false, "gold"),
    THOROUGHBRED("Чистокровная верховая", "thoroughbred", 1.03F, ManeStyle.SHORT, false, "bay"),
    APPALOOSA("Аппалуза", "appaloosa", 0.99F, ManeStyle.SHORT, false, "spotted"),
    QUARTER_HORSE("Квотерхорс", "quarter_horse", 0.98F, ManeStyle.SHORT, false, "varied"),
    CLYDESDALE("Клейдесдаль", "clydesdale", 1.16F, ManeStyle.FULL, true, "bay"),
    HAFLINGER("Хафлингер", "haflinger", 0.96F, ManeStyle.THICK, false, "chestnut"),
    MIXED("Помесь", "mixed", 1.00F, ManeStyle.VARIABLE, false, "inherited");

    public enum ManeStyle {
        LONG, THICK, FINE, WILD, FULL, SHORT, VARIABLE
    }

    private final String russianName;
    private final String id;
    private final float bodyScale;
    private final ManeStyle maneStyle;
    private final boolean featheredLegs;
    private final String visualCoat;

    HorseBreed(String russianName, String id, float bodyScale,
               ManeStyle maneStyle, boolean featheredLegs, String visualCoat) {
        this.russianName = russianName;
        this.id = id;
        this.bodyScale = bodyScale;
        this.maneStyle = maneStyle;
        this.featheredLegs = featheredLegs;
        this.visualCoat = visualCoat;
    }

    public String russianName() { return russianName; }
    public String id() { return id; }
    public float bodyScale() { return bodyScale; }
    public ManeStyle maneStyle() { return maneStyle; }
    public boolean hasFeatheredLegs() { return featheredLegs; }
    public String visualCoat() { return visualCoat; }

    public static HorseBreed byId(String id) {
        for (HorseBreed breed : values()) {
            if (breed.id.equals(id)) return breed;
        }
        return MIXED;
    }

    public static HorseBreed random() {
        HorseBreed[] pool = {
                FRIESIAN, SHIRE, ARABIAN, MUSTANG, ANDALUSIAN,
                AKHAL_TEKE, THOROUGHBRED, APPALOOSA, QUARTER_HORSE,
                CLYDESDALE, HAFLINGER
        };
        return pool[(int) (Math.random() * pool.length)];
    }
}
