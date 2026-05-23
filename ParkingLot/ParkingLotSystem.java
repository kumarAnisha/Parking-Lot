package ParkingLot;

import java.util.HashMap;
import java.util.Map;

import ParkingLot.ParkingSpotManager.ParkingSpotManager;

public class ParkingLotSystem {
    HashMap<VehicleType, ParkingSpotManager> parkingSpotManagers;
   
   public ParkingLotSystem(HashMap<VehicleType, ParkingSpotManager> parkingSpotManagers) {
        this.parkingSpotManagers = parkingSpotManagers;
        
    }
    public Ticket findParkingSpotAndPark(Vehicle vehicle) {
        VehicleType vehicleType = vehicle.vehicleType;
       ParkingSpotManager parkingSpotManager = parkingSpotManagers.get(vehicleType);
       System.out.println("finding parking spot");
       ParkingSpot parkingSpot = parkingSpotManager.getParkingSpot();
    if(parkingSpot == null) {
        System.out.println("No parking spot available for "+vehicleType);
       return null;
    }
   
        else {
            System.out.println("Parking spot "+parkingSpot.getParkingSpotId()+" is allocated for "+vehicle.id);
             
             Ticket ticket = new Ticket(parkingSpot);
             vehicle.assignTicket(ticket);
             return ticket;
        }
        
    
    }
    public Void freeParkingSpot(Vehicle vehicle) {
        ParkingSpotManager parkingSpotManger = parkingSpotManagers.get(vehicle.vehicleType);
        ParkingSpot parkingSpot =vehicle.getTicket().getParkingSpotType();
        parkingSpotManger.freeParkingSpot(parkingSpot);
        System.out.println("Parking spot "+ parkingSpot.getParkingSpotId() +" is free now");
        return null;
    }

    }

    


   
    
    


