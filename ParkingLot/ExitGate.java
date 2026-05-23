package ParkingLot;

import ParkingLot.CostCalculationStratergy.CalculationStrategy;
import ParkingLot.PaymentStratergy.PaymentStratergy;

public class ExitGate {
    CalculationStrategy calculationStrategy;
    ParkingLotSystem parkingLotSystem;
     public ExitGate(CalculationStrategy calculationStrategy, ParkingLotSystem parkingLotSystem) {
         this.parkingLotSystem = parkingLotSystem;
        this.calculationStrategy = calculationStrategy;

     }
  
    public void makePayment(Vehicle vehicle, PaymentStratergy paymentStratergy) {
        Ticket ticket = vehicle.getTicket();
        double amonut = calculationStrategy.calculateAmount(ticket);
        if(paymentStratergy.pay(amonut)) {
            System.out.println("Payment Success for vehicle "+vehicle.id);
           parkingLotSystem.freeParkingSpot(vehicle);
        }
         else {
             System.out.println("Payment failed for vehicle "+vehicle.id);
         }

    }
    
}
