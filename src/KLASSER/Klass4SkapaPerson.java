package KLASSER;
// Skapa en klass, Person. Vi ska hålla reda på personens
// Födelsedatum
// Namn
// GatuAdress
// PostNummer
// Postort

// Skapa en constructor! En person har alltid ett födelsedatum eller hur!
// Allt det andra behöver den inte ha...kan sättas senare "i livet"

// Gör properties (instansvariabler) - get??
// Vilka funktioner:
// - Namnge
// - BytAdress

// I main skapar du upp två personer. Du och en kompis. Sätt addresser för er två.
// Skriv kod så att den ena fl yttar in hos den andra!
public class Klass4SkapaPerson {
    public static void main(String[] args) {
        
        Klass4Person person1 = new Klass4Person("2000-01-03");
        person1.namnge("Alice");
        person1.bytAdress("ABC gatan", 12345, "Stockholm");

        Klass4Person person2 = new Klass4Person("2001-02-15");
        person2.namnge("Beatrice");
        person2.bytAdress("DEF gatan", 12367, "Västerås");

        System.out.println(person1);
        System.out.println(person2);

        // person1 flyttar till person2
        person1.bytAdress("DEF gatan", 12367, "Västerås");
        System.out.println(person1);

        // person1.flyttaAdress(person2);
        // System.out.println(person1);
    }

}
