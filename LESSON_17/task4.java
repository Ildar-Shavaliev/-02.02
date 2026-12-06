package org.example;

public class Main {

    public boolean isPalindromeWord(String str) {
        StringBuilder reversed = new StringBuilder(str).reverse();
        return reversed.toString().equals(str);
    }

    public static void main(String[] args) {
        Main palindrome = new Main();
        System.out.println(palindrome.isPalindromeWord("казак")); // true
        System.out.println(palindrome.isPalindromeWord("комок")); // true
        System.out.println(palindrome.isPalindromeWord("java"));  // false
    }
}