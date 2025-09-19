package STRÄNGHANTERING;

// Du har en strängvariabel som innehåller följande text, ”Hello, world”
// Skriv ut vilken position bokstaven w har i strängen (H har position 0). Ta fram positionen genom kod.

public class String3 {
    public static void main(String[] args) {
        String greeting = "Hello, world";
        
        // String greeting = "Hollow world";
        // int position = greeting.indexOf("wo");

        // greeting.lastIndexOf("w");
        int position = greeting.indexOf("w");
        System.out.println("The first H is in position:" + position);
    }
}
