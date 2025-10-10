package LEKTION8_EXEMPEL;

public class Exempel2MonthlyEmployee extends Exempel2Employee {

    private int monthlySalary;

    public Exempel2MonthlyEmployee(String kontonummer, String personnummer, int monthlySalary) {
        super(kontonummer, personnummer);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public int calculateSalary(){
        return monthlySalary;
    }
}

