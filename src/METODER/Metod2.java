package METODER;
// Skapa ett program med en ny metod. Metoden skall ta emot två inparametrar av typen string 
// och slå ihop dom till en sträng och returnera det nya värdet. 
// Anropa den nya metoden från main och skriv ut resultatet på skärmen.
public class Metod2 {
    public static void main(String[] args) {
        System.out.println(oneString("Hello", "World!"));

        String string1 = "Good";
        String string2 = "Weather!";

        System.out.println(oneString(string1, string2));
    }

    public static String oneString(String firstString, String secondString) {
        return firstString + " " + secondString;
    }

    
}
