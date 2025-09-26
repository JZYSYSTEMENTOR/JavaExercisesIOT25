package KLASSER;
// Skapa en klass Matratt
// den ska ha ett namn, pris, typ, antal kalorier
// Typ kan man tänka sig Vegetarisk, Vegansk, Kött
// Skapa upp några från main och lägg i en List.
// Skriv ut en dagens lunchmeny!
// Tips, tänk Listor och exemplet HockeyPlayer vi hade.

// Gruppuppgift 20250926
// 1. Gör Klass uppgift 1 Maträtt
// 2. Gör ett Lunchmeny system som liknar det vi gjorde i onsdags, som uppfyller följande funktioner:
// * Addera maträtt
// * Lista ut alla maträtter
// * Stänga program

// Extra:
// * Uppdatera befintliga maträtter
// * Ta bort befintliga maträtter
// * Felhantering om input inte är ett nummer/ en string som förväntas
// * Gör olika alternativ till metoder

// 1. skapa variabler hos klass Matratt
public class Klass1Matratt {
    String namn;
    double pris;
    String typ;
    int kalorier;

    // 2. höger klicka -> Source Action -> Generate Constructor
    public Klass1Matratt(String namn, double pris, String typ, int kalorier) {
        this.namn = namn;
        this.pris = pris;
        this.typ = typ;
        this.kalorier = kalorier;
    }

    // public Klass1Matratt(int kalorier) {
    //     // this.namn = namn;
    //     // this.pris = pris;
    //     // this.typ = typ;
    //     this.kalorier = kalorier;
    // }

    // // 6. Lägg till en metod för utskrivning
    // Alla klasser i Java ärver automatiskt från klassen Object, som är roten till alla klasser
    // och Object defineras som en metod, om man inte skriva över metoden så kommer hashcode visas
    // public String toString() {
    //     return getClass().getName() + "@" + Integer.toHexString(hashCode());
    // }
    
    public String toString() {
        return namn + " (" + typ + ") - " + pris + " kr, " + kalorier + " kcal";
    }
}
