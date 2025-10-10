package LEKTION8_EXEMPEL;

// Basklass
class Exempel1Konto {
    public double saldo;

    public Exempel1Konto(double saldo) {
        this.saldo = saldo;
    }
    // saldo = saldo + belopp
    public void insättning(double belopp) {
        saldo += belopp;
    }

    // saldo = saldo - belopp
    public void uttag(double belopp) {
        saldo -= belopp;
    }
}

