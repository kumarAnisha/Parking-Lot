package ParkingLot.PaymentStratergy;

public class OnlisPaymentStratergy implements PaymentStratergy{
    @Override
    public Boolean pay(double amount) {
        System.out.println("Payment of "+amount+" is done using online payment");
        return true;
    }
    
}
