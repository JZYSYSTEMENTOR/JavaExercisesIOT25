package LEKTION8_EXEMPEL;

public class Exempel4Washroom extends Exempel4Room {

    private int numberOfToilet;
    private int numberOfWashBasin;
    
    public Exempel4Washroom(String roomNumber, int floor, int numberOfTable, int numberOfLight, int numberOfToilet, int numberOfWashBasin) {
        super(roomNumber, floor, numberOfTable, numberOfLight);
        this.numberOfToilet = numberOfToilet;
        this.numberOfWashBasin = numberOfWashBasin;
    } 

    @Override
    public void describe() {
        System.out.printf(
            "Washroom %s is located on floor %d, has %d toilets, %d wash basins, %d tables and %d lights.\n",
            getRoomNumber(), getFloor(), numberOfToilet, numberOfWashBasin, getNumberOfTable(), getNumberOfLight());
    }

}