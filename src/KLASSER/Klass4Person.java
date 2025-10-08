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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Klass4Person {

    // Variabler övning 6
    private LocalDate fodelsedatum;
    private String namn;
    private String gatuadress;
    private int postnummer;
    private String postort;
    
    public Klass4Person(String fodelsedatum) {
        this.fodelsedatum =  LocalDate.parse(fodelsedatum);
    }

    public String getFodelsedatum() {        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return fodelsedatum.format(formatter);
    }

    public String getNamn() {
        return namn;
    }

    public String getGatuadress() {
        return gatuadress;
    }

    public int getPostnummer() {
        return postnummer;
    }

    public String getPostort() {
        return postort;
    }

    // skapa funktioner Namnge och BytAdress
    public void namnge (String namn) {
        this.namn = namn;
    }

    public void bytAdress (String gatuAdress, int postNummer, String postort) {
        this.gatuadress = gatuAdress;
        this.postnummer = postNummer;
        this.postort = postort;
    }
    // Lägg till en metod för smidigare adressändring
    public void flyttaAdress (Klass4Person annanPerson) {
        this.gatuadress = annanPerson.gatuadress;
        this.postnummer = annanPerson.postnummer;
        this.postort = annanPerson.postort;
    }

    public String toString() {
        return String.format ("%s (%s) \n%s, %d %s",
                namn, fodelsedatum, gatuadress, postnummer, postort);
    }
}
