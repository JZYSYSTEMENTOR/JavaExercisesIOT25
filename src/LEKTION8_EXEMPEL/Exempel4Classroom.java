package LEKTION8_EXEMPEL;

public class Exempel4Classroom extends Exempel4Room {

    private boolean isBookedToday;
    private String bookedBy;

    public Exempel4Classroom(String roomNumber, int floor, int numberOfTable, int numberOfLight) {
        super(roomNumber, floor, numberOfTable, numberOfLight);
        this.isBookedToday = false;
        this.bookedBy = "";
    }

    // Metod för att boka rum
    public void bookRoom(String teacherName) {
        isBookedToday = true;
        bookedBy = teacherName;
        System.out.printf("Classroom %s has been booked today by %s.", getRoomNumber(), bookedBy);
    }

    // Metod för att avboka rum
    public void cancelBooking() {
        if (isBookedToday) {
            System.out.printf("Booking for classroom %s has been cancelled.%n", getRoomNumber());
            isBookedToday = false;
            bookedBy = "";
        } 
        else {
            System.out.printf("Classroom %s was not booked today.%n", getRoomNumber());
        }
    }

    // metod för att visa status för klassrummet
    public void showBookingStatus() {
        if (isBookedToday) {
            System.out.printf("Classroom %s is booked today by %s.%n", getRoomNumber(), bookedBy);
        } 
        else {
            System.out.printf("Classroom %s is available today.", getRoomNumber());
        }
    }

    @Override
    public void describe() {
        super.describe();
        System.out.println();
        showBookingStatus();
    }
}
