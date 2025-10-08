package KLASSER;
// Fortsättning på övning 2.
// Sätt alla instansvariablerna som privata (OM NI INTE REDAN GJORT DET).
// Skapa en konstruktor (ifall du vet vad det är,m annars tar vi det senare) som tar in alla parametrar. 
// Skapa getters och setters för samtliga instansvariabler.
// I Main skapa ett objekt av Student och skriv ut all data via getters and setters.
public class Klass3Student {

    // String fornamn;
    // String efternamn;
    // String namnSkola;
    // int alder;

    private String fornamn;
    private String efternamn;
    private String namnSkola;
    private int alder;
    
    
    public Klass3Student(String fornamn, String efternamn, String namnSkola, int alder) {
        this.fornamn = fornamn;
        this.efternamn = efternamn;
        this.namnSkola = namnSkola;
        this.alder = alder;
    }

    public String toString() {
        return fornamn + " " + efternamn + ", " + alder + " år gammal, studerar på " + namnSkola + ".";
    }

    public String getFornamn() {
        return fornamn;
    }

    public void setFornamn(String fornamn) {
        this.fornamn = fornamn;
    }

    // public String getEfternamn() {
    //     return efternamn;
    // }

    // public void setEfternamn(String efternamn) {
    //     this.efternamn = efternamn;
    // }

    // public String getNamnSkola() {
    //     return namnSkola;
    // }

    // public void setNamnSkola(String namnSkola) {
    //     this.namnSkola = namnSkola;
    // }

    // public int getAlder() {
    //     return alder;
    // }

    // public void setAlder(int alder) {
    //     this.alder = alder;
    // }
    
}
