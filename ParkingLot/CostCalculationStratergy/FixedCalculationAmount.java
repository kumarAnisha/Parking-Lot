package ParkingLot.CostCalculationStratergy;

import ParkingLot.Ticket;

public class FixedCalculationAmount implements CalculationStrategy{
    private double amount;
    public FixedCalculationAmount(double amount) {
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }
    @Override
    public double calculateAmount(Ticket ticket) {
        // TODO Auto-generated method stub
       return amount;
    }
    
}
