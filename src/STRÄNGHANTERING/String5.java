package STRÄNGHANTERING;
// Du har en Sträng som heter containNumbers, skriv in “1234”, 
// skriv kod som kontrollerar om strängen innehåller siffror eller ej.

public class String5 {
    public static void main(String[] args) {
        String containNumbers = "1234";

        // System.out.println(containNumbers.length());
        boolean isTure = false;

        for (int i = 0; i < containNumbers.length(); i++) {
            // returnerar tecken som motsvarar positionen
            char c = containNumbers.charAt(i);
            System.out.println(c);
            // isDigit verify wheter the character is a digit
            if (Character.isDigit(c)) {
                isTure = true;
                break;
            }           
        }

        if (isTure)
            System.out.println("The string contains number.");
        else
            System.out.println("The string does not contain any number.");

        // Regular expression = Regex
        // .* = any text
        // \\d = a digit between 0 - 9
        // System.out.println(containNumbers.matches(".*\\d.*"));
    }
}
