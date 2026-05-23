package ParkingLot;
import java.util.HashMap;
import java.util.Map;

import ParkingLot.CostCalculationStratergy.CalculationStrategy;
import ParkingLot.CostCalculationStratergy.FixedCalculationAmount;
import ParkingLot.ParkingSpotManager.FourWheerParkingSpot;
import ParkingLot.ParkingSpotManager.ParkingSpotManager;
import ParkingLot.ParkingSpotManager.TwoWheelerParkingSpotManager;
import ParkingLot.ParkingStratergy.NearestParking;
import ParkingLot.ParkingStratergy.ParkingStratergy;
import ParkingLot.PaymentStratergy.CashPaymentStratergy;
import ParkingLot.PaymentStratergy.PaymentStratergy;


public class ParkVehicle {
    public static void main(String[] args) {
        ParkingSpot parkingSpot1 = new ParkingSpot(1);
        ParkingSpot parkingSpot2 = new ParkingSpot(2);  
        ParkingSpot parkingSpot3 = new ParkingSpot(3);
        ParkingSpot parkingSpot4 = new ParkingSpot(4);
        ParkingSpot parkingSpot5 = new ParkingSpot(5);
        ParkingStratergy parkingStratergy = new NearestParking();
        ParkingSpotManager parkingSpotManager = new TwoWheelerParkingSpotManager(parkingStratergy);
        parkingSpotManager.addParkingSpot(parkingSpot1);
        parkingSpotManager.addParkingSpot(parkingSpot2);
        parkingSpotManager.addParkingSpot(parkingSpot3);
      ParkingSpotManager parkingSpotManager2 = new FourWheerParkingSpot(parkingStratergy);
      parkingSpotManager2.addParkingSpot(parkingSpot4);
      parkingSpotManager2.addParkingSpot(parkingSpot5);
      HashMap<VehicleType, ParkingSpotManager> parkingSpotManagerMap = new HashMap<>();
      parkingSpotManagerMap.put(VehicleType.TWO_WHEELER, parkingSpotManager);
      parkingSpotManagerMap.put(VehicleType.FOUR_WHEELER, parkingSpotManager2);
      ParkingLotSystem parkingLotSystem = new ParkingLotSystem(parkingSpotManagerMap);
      EntryGate entryGate = new EntryGate(1,parkingLotSystem);
      PaymentStratergy paymentStratergy = new CashPaymentStratergy();
      CalculationStrategy calculationStrategy = new FixedCalculationAmount(500);
      ExitGate exitGate = new ExitGate(calculationStrategy, parkingLotSystem);
        Vehicle vehicle1 = new Vehicle(1, VehicleType.FOUR_WHEELER);
       Vehicle vehicle2 = new Vehicle(2, VehicleType.FOUR_WHEELER);
       Vehicle vehicle3 = new Vehicle(3, VehicleType.TWO_WHEELER);  
         Vehicle vehicle4 = new Vehicle(4, VehicleType.FOUR_WHEELER);
            Vehicle vehicle5 = new Vehicle(5, VehicleType.FOUR_WHEELER);
          Thread t1 = new Thread(()->{
              Ticket ticket1 = entryGate.parkVehicle(vehicle1);
              if(ticket1 != null) {
                  try {
                      Thread.sleep(2000);
                  } catch (InterruptedException e) {
                      // TODO Auto-generated catch block
                      e.printStackTrace();
                  }
                  exitGate.makePayment(vehicle1, paymentStratergy);
              }
          });
          Thread t2 = new Thread(()->{
              Ticket ticket2 = entryGate.parkVehicle(vehicle2);
              if(ticket2 != null) {
                  try {
                      Thread.sleep(3000);
                  } catch (InterruptedException e) {
                      // TODO Auto-generated catch block
                      e.printStackTrace();
                  }
                  exitGate.makePayment(vehicle2, paymentStratergy);
              }
          });
          t1.start();
          t2.start();

    }
}
