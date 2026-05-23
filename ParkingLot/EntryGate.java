package ParkingLot;

import java.util.Map;

import ParkingLot.ParkingSpotManager.ParkingSpotManager;

public class EntryGate {
     
    ParkingLotSystem parkingLotSystem;
    int gateId;
    public EntryGate(int gateId, ParkingLotSystem parkingLotSystem) {
        this.gateId = gateId;
        this.parkingLotSystem = parkingLotSystem;
    }
    public Ticket parkVehicle(Vehicle vehicle){
        return parkingLotSystem.findParkingSpotAndPark(vehicle);
    }

}
