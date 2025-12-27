package Oops.ParkingLot;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private List<ParkingSpot>spots;
    public ParkingLot(int bikeSpots, int carSpots, int busSpots){
        spots=new ArrayList<>();
        int idCounter=1;
        for(int i=0;i<bikeSpots;i++){
            spots.add(new ParkingSpot(idCounter++,VehicalType.BIKE));
        }
        for(int i=0;i<carSpots;i++){
            spots.add(new ParkingSpot(idCounter++,VehicalType.CAR));
        }
        for(int i=0;i<busSpots;i++) {
            spots.add(new ParkingSpot(idCounter++, VehicalType.BUS));
        }
    }
    public void parkVehical(Vehical vehical){
        for(ParkingSpot spot: spots){
            if(spot.canFit(vehical)){
                spot.park(vehical);
                System.out.println(vehical.getType()+ " " + vehical.getLisence()+ " parked at Spot ID:"+ spot.getId());
                return;
            }
        }
        System.out.println("Parking is full for "+ vehical.getType());
    }
    public void removeVehical(String lisencePlate ){
        for(ParkingSpot spot:spots){
            if(!spot.isFree()&& spot.getCurrentVehical().getLisence().equals(lisencePlate)){
                spot.remove();
                System.out.println("Vehical "+ lisencePlate+ " is removed form spot ID: "+ spot.getId() );
                return;
            }
        }
        System.out.println("Vehical" + lisencePlate + " not found" );
    }
    public void displayStatus(){
        System.out.println("---Current Status---");
        for(ParkingSpot spot:spots){
            if(!spot.isFree()) System.out.println(" spot " + spot.getId() + " is occupied");
        }
        System.out.println("--------------------");
    }
}
