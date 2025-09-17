package INTRO;
// a. Skapa en variabel(string) med ditt namn.
// b. Skriv ut Hello + ditt namn i Console applikationen på skärmen.
public class Intro2 {
    // 2. Hello name
    public static void main (String[] args) {
        String name = "Zhengyao";
        // Local Variable Type Inference, identify automatically the type 
        // Can only be used as Local variables
        var name1 = "Zhengyao";
        System.out.println("Hello " + name);
    }
}
