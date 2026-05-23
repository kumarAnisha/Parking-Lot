package ParkingLot.PaymentStratergy;

public class CashPaymentStratergy implements PaymentStratergy{
    @Override
    public Boolean pay(double amount) {
        System.out.println("Payment of "+amount+" is done using cash");
        return true;
    }
    
}
