package ru.vipinetta.horsekingdom.genetics;

/** Игровые породные линии мода. */
public enum HorseBreed {
    FRIESIAN("Фризская", "friesian"),
    SHIRE("Шайрская", "shire"),
    ARABIAN("Арабская", "arabian"),
    MUSTANG("Мустанг", "mustang"),
    ANDALUSIAN("Андалузская", "andalusian"),
    AKHAL_TEKE("Ахалтекинская", "akhal_teke"),
    THOROUGHBRED("Чистокровная верховая", "thoroughbred"),
    APPALOOSA("Аппалуза", "appaloosa"),
    QUARTER_HORSE("Квотерхорс", "quarter_horse"),
    CLYDESDALE("Клейдесдаль", "clydesdale"),
    HAFLINGER("Хафлингер", "haflinger"),
    MIXED("Помесь", "mixed");

    private final String russianName;
    private final String id;

    HorseBreed(String russianName, String id) {
        this.russianName = russianName;
        this.id = id;
    }

    public String russianName() { return russianName; }
    public String id() { return id; }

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
