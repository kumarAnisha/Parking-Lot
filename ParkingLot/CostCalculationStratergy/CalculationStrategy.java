package ParkingLot.CostCalculationStratergy;

import ParkingLot.Ticket;

public interface CalculationStrategy {
    public double calculateAmount(Ticket ticket);
}
