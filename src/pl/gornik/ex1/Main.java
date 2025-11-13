package pl.gornik.ex1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Dziś jest " + Day.THURSDAY);

        System.out.println();

        for (Day day : Day.values()) {
            System.out.println(day.getTranslation());
        }

        System.out.println();

        System.out.println(Day.valueOf("SUNDAY"));
    }
}
