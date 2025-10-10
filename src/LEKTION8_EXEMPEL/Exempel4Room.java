package LEKTION8_EXEMPEL;

public class Exempel4Room {

    private String roomNumber;
    private int floor;
    private int numberOfTable;
    private int numberOfLight;

    public Exempel4Room(String roomNumber, int floor, int numberOfTable, int numberOfLight) {
        this.roomNumber = roomNumber;
        this.floor = floor;
        this.numberOfTable = numberOfTable;
        this.numberOfLight = numberOfLight;
    } 

    public void describe() {
        System.out.printf("This room is located on floor %d, number %s, has %d tables and %d lights available.", floor, roomNumber, numberOfTable, numberOfLight);
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getFloor() {
        return floor;
    }

    public int getNumberOfTable() {
        return numberOfTable;
    }

    public int getNumberOfLight() {
        return numberOfLight;
    }
    
    
}
