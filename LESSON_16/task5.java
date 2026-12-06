package org.example;

public class Main {
    public static String fixText(String text) {
        return Capitalizator.capitalize(
                text.trim()
                        .replace("“", "«")
                        .replace("”", "»")
                        .replace("цевилизаций", "цивилизаций")
        );
    }

    public static void main(String[] args) {
        System.out.println(fixText("  “цевилизаций”  "));
        System.out.println(fixText("цевилизаций"));
    }
}

class Capitalizator {
    public static String capitalize(String text) {
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    public static void main(String[] args) {
        System.out.println(capitalize("привет"));
        System.out.println(capitalize("мир"));
    }
}
