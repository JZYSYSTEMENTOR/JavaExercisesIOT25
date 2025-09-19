package STRÄNGHANTERING;

import java.util.Scanner;
// Gör ett program där användaren får mata in en mening t ex ”Detta är min text
// som jag matar in”. Programmet skall räkna ut hur många ord meningen består av
// och meddela användaren om detta.

public class String6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Skriv en text!");

        String sentence = scanner.nextLine().trim();

        int numberOfWords = 0;
        boolean insideAWord = false;

        for (int i = 0; i < sentence.length(); i++) {
            char character = sentence.charAt(i);

            if (character != ' ' && !insideAWord) {
                insideAWord = true;
                numberOfWords++;
            }
            else if (character == ' ') {
                insideAWord = false;
            }
        }

        System.out.printf("The sentence is consists of %d ord.", numberOfWords);

        scanner.close();

        // String text = scanner.nextLine().trim();

        // \s = whitespace, + = one or more
        // one more \ in front of \s = escape the backslash,
        // String[] ord = text.split("\\s+");

        // int ordAntal = ord.length;

        // System.out.println("Antal ord i din text:" + ordAntal);

        // isLetterOrDigit()
        // isWhitespace()
    }
}
