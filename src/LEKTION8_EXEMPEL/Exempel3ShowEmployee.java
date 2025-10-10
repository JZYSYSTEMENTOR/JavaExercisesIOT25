package LEKTION8_EXEMPEL;

import java.util.ArrayList;
import java.util.Arrays;

// Method Overloading
public class Exempel3ShowEmployee {
    public static void main(String[] args) {
    var oliver = new Exempel2HourlyEmployee("12345", "0805280000", 120);
    oliver.setHoursWorked(20);

    var stefan = new Exempel2MonthlyEmployee("11122", "7208030000", 10000);

    var josefine = new Exempel2HourlyEmployee("555588", "0203300000", 130);
    josefine.setHoursWorked(30);

    var allEmployees = new ArrayList<Exempel2Employee>(Arrays.asList(oliver, stefan, josefine));

    // System.out.println(stefan.calculateSalary());
    // System.out.println(josefine.calculateSalary());
    
    //Polymorphism 
    for(Exempel2Employee x : allEmployees ){
        int salary = x.calculateSalary();
        x.sendPayment(salary);
        }
    }
}
