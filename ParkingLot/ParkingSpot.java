package ParkingLot;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingSpot {
    Lock lock;
private int parkingSpotId;
private boolean isOccupied;
public ParkingSpot(int parkingSpotId) {
    lock = new ReentrantLock();
    this.parkingSpotId = parkingSpotId;
    this.isOccupied = false;}
public int getParkingSpotId() {
    return parkingSpotId;   }
   
public void resetOccupied() {
    isOccupied = false;
}
public boolean setOccupied() {   
    boolean flag = false;
    if(this.isOccupied == false){

    
    try{
        
        lock.lock();
        if(this.isOccupied == false) {
        Thread.sleep(2000);
        isOccupied = true;
        flag = true;
            
       
           
        }
    }
        
             
    
    catch(Exception e) {
        e.printStackTrace();
     }   finally {
        lock.unlock();
    }}
    return flag;
       }
public Object getParkingSpotType() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getParkingSpotType'");
}
    
} 