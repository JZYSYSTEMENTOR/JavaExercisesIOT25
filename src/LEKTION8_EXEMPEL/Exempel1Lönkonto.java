package LEKTION8_EXEMPEL;

// Underklass: Lönkonto
class Exempel1Lönkonto extends Exempel1Konto{
    private double lön;

    public Exempel1Lönkonto(double saldo, double lön) {
        super(saldo);  // anropa basklassens konstruktor
        this.lön = lön;
    }
    
    @Override
    public String toString() {
        return String.format("\nDin lön är %s och ditt saldo är %s", lön, saldo);
    }
}

