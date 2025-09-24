package METODER;

import java.text.DecimalFormat;

// Skapa en metod som räknar ut hur mycket momsen blir på en viss summa. 
// Summan skall vara en parameter av typen int. 
// Metoden skall returnera momsvärdet
public class Metod3 {
    public static void main(String[] args) {
        int prisCheeseBurger = 17;
        
        System.out.println(raknaUtMomsen(prisCheeseBurger));
    }

    public static double raknaUtMomsen (int summan) {
        double moms = (double)summan * 0.2;
        return (moms);
    }

    // If you just need to display → use String.format or DecimalFormat.
    // If you need actual numeric rounding → use Math.round or BigDecimal.
}
