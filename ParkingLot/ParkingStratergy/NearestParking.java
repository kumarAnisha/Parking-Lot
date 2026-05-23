package ParkingLot.ParkingStratergy;

import java.util.List;

import ParkingLot.ParkingSpot;

public class NearestParking implements ParkingStratergy{
    @Override
    public ParkingSpot getParkingSpot(List<ParkingSpot> parkingSpots) {
        for(ParkingSpot parkingSpot: parkingSpots) {
            if(parkingSpot.setOccupied()==true) {
                
                return parkingSpot;
            }
        }
        return null;
    }
    
}
