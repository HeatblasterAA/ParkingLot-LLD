package org.example.Entity;

public class ParkingSpot {

    private final String spot_id;
    private boolean isFree = true;

    public ParkingSpot(String spot_id){
        this.spot_id = spot_id;
    }

    public  boolean isFree(){
        return isFree;
    }

    public  void occupySpot(){
        isFree = false;

    }

    public void releaseSpot(){
        isFree = true;
    }

    public String getSpot_id() {
        return spot_id;
    }
}
