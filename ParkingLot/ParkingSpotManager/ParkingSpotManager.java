package ParkingLot.ParkingSpotManager;

import java.util.List;

import ParkingLot.ParkingSpot;
import ParkingLot.ParkingStratergy.ParkingStratergy;

import java.util.ArrayList;

public class ParkingSpotManager {
    
    List<ParkingSpot> parkingSpots;
    ParkingStratergy parkingStratergy;
    ParkingSpotManager(ParkingStratergy parkingStratergy) {
        parkingSpots = new ArrayList<>();
        this.parkingStratergy = parkingStratergy;
    }
    public void addParkingSpot(ParkingSpot parkingSpot) {
        parkingSpots.add(parkingSpot);
    }
    public void removeParkingSpot(ParkingSpot parkingSpot) {
        parkingSpots.remove(parkingSpot);
    }
    public ParkingSpot getParkingSpot() {
        return parkingStratergy.getParkingSpot(parkingSpots);
    }
    public void setParkingStratergy(ParkingStratergy parkingStratergy) {
        this.parkingStratergy = parkingStratergy;
    }
   
    public void freeParkingSpot(ParkingSpot parkingSpot) {
        parkingSpot.resetOccupied();
    }

}
