package org.example;

public class Main {
    private boolean isCapsLock = false;

    public void capsLock() {
        isCapsLock = !isCapsLock;
    }

    public void print(String text) {
        System.out.println(isCapsLock ? text.toUpperCase() : text);
    }

    public static void main(String[] args) {
        Main editor = new Main();
        editor.print("привет");
        editor.capsLock();
        editor.print("привет");
        editor.capsLock();
        editor.print("мир");
    }
}