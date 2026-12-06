package kinetic.model;

import java.util.List;

public enum BodyType {
    BODY("Простое тело", List.of()),
    CAR("Автомобиль", List.of(
            new ExtraField("Число пассажиров: ", true),
            new ExtraField("Масса одного пассажира, кг: ", false))),
    ROLLING_BALL("Катящийся шар", List.of(
            new ExtraField("Радиус, м: ", false)));

    private final String title;
    private final List<ExtraField> extraFields;

    BodyType(String title, List<ExtraField> extraFields) {
        this.title = title;
        this.extraFields = extraFields;
    }

    public String getTitle() {
        return title;
    }

    public List<ExtraField> getExtraFields() {
        return extraFields;
    }
}
