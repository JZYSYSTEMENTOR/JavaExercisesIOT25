package LEKTION8_EXEMPEL;

public class Exempel2HourlyEmployee extends Exempel2Employee {

    private int hourlySalary;
    private int hoursWorked;

    public Exempel2HourlyEmployee(String kontonummer, String personnummer, int hourlySalary) {
        super(kontonummer, personnummer);
        this.hourlySalary = hourlySalary;
    }

    public void setHoursWorked(int hours){
        this.hoursWorked = hours;
    }

    @Override
    public int calculateSalary() {
        return hourlySalary * hoursWorked;
    } 
}

