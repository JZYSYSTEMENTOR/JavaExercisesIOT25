package LEKTION8_EXEMPEL;

public class Exempel1VisaKontoInfo {
    public static void main(String[] args) {
        Exempel1Lönkonto kontoLon = new Exempel1Lönkonto(50000, 35000);

        kontoLon.insättning(-20000);
        // Exempel1Sparkonto kontoSpar = new Exempel1Sparkonto(30000, 0.02);
        
        System.out.println(kontoLon);
        // System.out.println(kontoSpar);

    }
}
