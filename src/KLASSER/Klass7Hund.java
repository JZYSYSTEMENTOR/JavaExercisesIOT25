package KLASSER;

public class Klass7Hund {
    // För varje hund som registreras skall finnas namn, ras, ålder och vikt.       
   private String namn;
   private String ras;
   private int alder;
   private double vikt;
   private double svanslangd;


   public Klass7Hund(String namn, String ras, int alder, double vikt) {
    this.namn = namn;
    this.ras = ras;
    this.alder = alder;
    this.vikt = vikt;
    this.svanslangd = setSvanslangd();
   }

   public String getNamn() {
    return namn;
   }

   public double getSvanslangd() {
    return svanslangd;
   }

    // formeln: svanslängden=åldern*vikten/10
   public double setSvanslangd() {
    if (this.ras.equalsIgnoreCase("tax") || this.ras.equalsIgnoreCase("taxar")) {
        return 3.7;
    }
    return this.alder * this.vikt / 10;
   }
   
    // svanslängden skrivas ut, t.ex. Fido Pudel 4 år 7 kg svans=2.8 eller Nisse Tax 6 år 8 kg svans=3.7
   public String toString() {
    return this.namn + " " + this.ras + " " + this.alder + " år " + this.vikt + " kg " + "svans = " + this.svanslangd + " cm."; 
   }
   
}
