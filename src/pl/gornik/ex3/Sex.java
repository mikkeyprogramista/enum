package pl.gornik.ex3;

public enum Sex {
    MALE    ("Mężczyzna"),
    FEMALE  ("Kobieta");

    private final String name;

    Sex(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static Sex getSex(String sex) {
        return switch (sex) {
            case "Mężczyzna" -> Sex.MALE;
            case "Kobieta" -> Sex.FEMALE;
            default -> null;
        };
    }
}
