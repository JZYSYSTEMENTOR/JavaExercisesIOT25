package LEKTION8_EXEMPEL;

import java.util.ArrayList;

public class Exempel4Office extends Exempel4Room {

    private ArrayList<String> regularEmployees;

    public Exempel4Office(String roomNumber, int floor, int numberOfTable, int numberOfLight) {
        super(roomNumber, floor, numberOfTable, numberOfLight);
        this.regularEmployees = new ArrayList<>();
    }

    // lägg till ett namn i lista
    public void addEmployee(String employeeName) {
        regularEmployees.add(employeeName);
    }

    // Visa alla medarbetare med foreach loop
    public void showRegularEmployees() {
        if (regularEmployees.isEmpty()) {
            System.out.println("No employees are assigned to office " + getRoomNumber());
        } 
        else {
            System.out.println("Regular employees in office " + getRoomNumber() + ":");
            for (String name : regularEmployees) {
                System.out.println("- " + name);
            }
        }
    }

    @Override
    public void describe() {
        super.describe(); // 
        System.out.println(); 
        showRegularEmployees();
    }
}
