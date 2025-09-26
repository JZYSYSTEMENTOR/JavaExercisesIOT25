package KLASSER;
// Skapa en klass Student
// Den ska ha ett förnamn, efternamn, namn på skolan som studenten
// studerar på samt ålder på studenten,
// I Main skapa ett objekt av Student och tilldela instansvariablerna ett värde.
// Skriv sedan ut värdet på instansvariablerna.

public class Klass2StudentInformation {
    public static void main(String[] args) {
         // Skapa ett Student-objekt
        Klass2Student s1 = new Klass2Student();
        
        // Tilldela värden
        s1.fornamn = "Maria";
        s1.efternamn = "Persson";
        s1.namnSkola = "Nackademin";
        s1.alder = 31;
        
        // Skriv ut värden
        System.out.println("Förnamn: " + s1.fornamn);
        System.out.println("Efternamn: " + s1.efternamn);
        System.out.println("Skola: " + s1.namnSkola);
        System.out.println("Ålder: " + s1.alder);
    }       
}
