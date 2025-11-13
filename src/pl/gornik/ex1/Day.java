package pl.gornik.ex1;

public enum Day {
    MONDAY      ("Poniedziałek"),
    TUESDAY     ("Wtorek"),
    WEDNESDAY   ("Środa"),
    THURSDAY    ("Czwartek"),
    FRIDAY      ("Piątek"),
    SATURDAY    ("Sobota"),
    SUNDAY      ("Niedziela");

    private final String translation;

    Day(String translation) {
        this.translation = translation;
    }

    public String getTranslation() {
        return translation;
    }
}
