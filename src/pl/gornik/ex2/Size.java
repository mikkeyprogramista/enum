package pl.gornik.ex2;

import java.util.Optional;

public enum Size {
    SMALLEST  ("XXS"),
    SMALLER   ("XS"),
    SMALL     ("S"),
    MEDIUM    ("M"),
    LARGE     ("L"),
    LARGER    ("XL"),
    LARGEST   ("XXL");

    private final String shortcut;

    Size(String shortcut) {
        this.shortcut = shortcut;
    }

    public String getShortcut() {
        return shortcut;
    }

    public void displaySizeInfo() {
        System.out.println("Rozmiar to: " + this + " Skrót to: " + shortcut);
    }

    public static Optional<Size> getSizeFromShortcut(String shortcut) {
        for (Size size : Size.values()) {
            if (size.shortcut.equals(shortcut)) {
                return Optional.of(size);
            }
        }

        return Optional.empty();
    }
}
