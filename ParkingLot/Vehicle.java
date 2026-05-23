package ParkingLot;

public class Vehicle {
    int id;
    VehicleType vehicleType;
    Ticket ticket;
    public Vehicle(int id, VehicleType vehicleType) {
        this.id = id;
        this.vehicleType = vehicleType;
    }
    public void assignTicket(Ticket ticket) {
        this.ticket = ticket;
    }
    public Ticket getTicket() {
        return ticket;
    }

}
