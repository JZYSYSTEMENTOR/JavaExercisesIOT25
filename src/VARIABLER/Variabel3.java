package VARIABLER;
// a. Skapa en variabel String name med ditt namn
// b. Skapa en int age med din ålder.
// c. Skriv sedan ut Jag heter Kalle (innehållet i name) och är 27(innehållet i age) år.
public class Variabel3 {
    // 3. String och int
    public static void main (String[] args) {
        String name = "Zhengyao";
        // String age = "32";
        int age = 32;

        System.out.println();
        System.out.println("Jag heter " + name + ", och jag är " + age + " år gammal.");
        System.out.printf("Jag heter %s, och jag är %d år gammal.\n", name, age);
        // %s: Placeholder for a string
        // %n: Prints a new line (like \n, but platform-independent)
        // %d: Placeholder for an integer
        // %c: Placeholder to print a single character 

    }
}
