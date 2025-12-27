package Oops.ParkingLot;

public abstract class Vehical {
    private String lisence;

    public String getLisence() {
        return lisence;
    }

    private VehicalType type;
    public Vehical(String lisence, VehicalType type){
        this.lisence=lisence;
        this.type=type;
    }
    public VehicalType getType(){return type;}
}
