package pl.gornik.ex3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Person wojtek = new Person(
                "Wojciech",
                "Nowocień",
                Sex.FEMALE,
                "2008-06-07",
                "1111111111111");
        Person mateusz = new Person(
                "Mateusz",
                "Skrzynceki",
                Sex.MALE,
                "2009-11-06",
                "1111111111111");
        Person andrzej = new Person(
                "Andrzej",
                "Grabka",
                Sex.MALE,
                "2009-03-02",
                "1111111111111");

        List<Person> persons = new ArrayList<>();
        persons.add(wojtek);
        persons.add(mateusz);
        persons.add(andrzej);

        Person newPerson;
        String firstName;
        String lastName;
        Sex sex;
        String birthday;
        String pesel;

        do {
            System.out.println("Chcesz dodać osobę? [TAK | NIE]");
            String choice = sc.nextLine();

            if (choice.equals("NIE")) {
                break;
            }

            System.out.println("Podaj imię:");
            firstName = sc.nextLine();

            System.out.println("Podaj nazwisko:");
            lastName = sc.nextLine();

            System.out.println("Podaj płeć [Mężczyzna | Kobieta]:");
            sex = Sex.getSex(sc.nextLine());

            System.out.println("Podaj urodziny:");
            birthday = sc.nextLine();

            System.out.println("Podaj pesel:");
            pesel = sc.nextLine();

            newPerson = new Person(
                    firstName,
                    lastName,
                    sex,
                    birthday,
                    pesel);
            persons.add(newPerson);
        } while (true);

        for (Person person : persons) {
            System.out.println(person);
        }
    }
}
