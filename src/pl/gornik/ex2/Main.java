package pl.gornik.ex2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Wybierz rozmiar po skrócie: ");
        String shortcut = sc.nextLine();
        Size size = Size.getSizeFromShortcut(shortcut)
                        .orElse(Size.MEDIUM);
        System.out.println("Twój rozmiar: " + size);

        System.out.println();

        for (Size element : Size.values()) {
            System.out.println(element.getShortcut());
        }

        System.out.println();

        System.out.println(Size.valueOf("LARGE"));
    }
}
