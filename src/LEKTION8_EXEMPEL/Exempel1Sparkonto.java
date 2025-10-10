package LEKTION8_EXEMPEL;

// Underklass: Sparkonto
class Exempel1Sparkonto extends Exempel1Konto {
    private double ränta;

    public Exempel1Sparkonto(double saldo, double ränta) {
        super(saldo);
        this.ränta = ränta;
    }

    @Override
    public String toString() {
        return String.format("\nDitt saldo är %s och din ränta är %.2f.", saldo, ränta);
    }
}

