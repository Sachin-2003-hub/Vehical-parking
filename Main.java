package Oops.ParkingLot;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot=new ParkingLot(2,2,1);
        Vehical bike1=new Bike("UP 33-123");
        Vehical car1=new Car("UP 32-456");
        Vehical car2=new Car("UP 35-789");
        Vehical car3=new Car("GJ 27-789");

        lot.parkVehical(bike1);
        lot.parkVehical(car1);
        lot.parkVehical(car2);
        lot.parkVehical(car3);
        lot.displayStatus();
        lot.removeVehical("UP 35-789");
        lot.parkVehical(car3);
    }
}
