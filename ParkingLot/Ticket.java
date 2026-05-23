package ParkingLot;

import java.sql.Time;

public class Ticket {
    private ParkingSpot parkingSpotId;
    Time entryTime;
    public Ticket(ParkingSpot parkingSpotId) {
        this.parkingSpotId = parkingSpotId;
      
        this.entryTime = new Time(System.currentTimeMillis());
    }
    ParkingSpot getParkingSpotType(){
    return parkingSpotId;
    }
   

}
