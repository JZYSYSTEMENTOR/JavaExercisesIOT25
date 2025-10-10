package LEKTION8_EXEMPEL;

public class Exempel2Employee {
    
    private String kontonummer;
    private String personnummer;

    public Exempel2Employee(String kontonummer, String personnummer) {
        this.kontonummer = kontonummer;
        this.personnummer = personnummer;
    }   

    public int calculateSalary() {
        return 0;
    }

    public void sendPayment(int belopp) {
        System.out.printf("Just faking sending %d to %s\n", belopp, kontonummer);
    }
}


