package KLASSER;
// Fortsättning på övning 2.
// Sätt alla instansvariablerna som privata (OM NI INTE REDAN GJORT DET).
// Skapa en konstruktor (ifall du vet vad det är,m annars tar vi det senare) som tar in alla parametrar. Skapa getters och setters för samtliga
// instansvariabler.
// I Main skapa ett objekt av Student och skriv ut all data via getters and setters.

// betonar getter & setter
public class Klass3StudentInformation {
    public static void main(String[] args) {
        Klass3Student student1 = new Klass3Student("Maria", "Persson", "Nackademin", 31);

        // Klass3Student s1 = new Klass3Student();
        
        // // Tilldela värden
        // s1.fornamn = "Maria";
        // s1.efternamn = "Persson";
        // s1.namnSkola = "Nackademin";
        // s1.alder = 31;

        System.out.println(student1.getFornamn()); 

        student1.setFornamn("Anna");
        
        System.out.println(student1.getFornamn()); 
        // System.out.println(student1.getFornamn());
        // student1.setFornamn("Anna");
        // System.out.println(student1.getFornamn());
        // System.out.println(student1); 
    }
}


