package Oops.ParkingLot;

public class ParkingSpot {
    private int id;
    public int getId(){
        return id;
    }
    private VehicalType vehicalType;

    public Vehical getCurrentVehical() {
        return currentVehical;
    }

    private Vehical currentVehical;
    public ParkingSpot(int id, VehicalType vehicalType){
        this.id=id;
        this.vehicalType=vehicalType;
    }
    public boolean isFree(){
        return currentVehical==null;
    }
    public boolean canFit(Vehical vehical){
        return isFree()&&vehical.getType().equals(this.vehicalType);
    }
    public void park(Vehical vehical){
        this.currentVehical=vehical;
    }
    public void remove(){
        this.currentVehical=null;
    }
}

