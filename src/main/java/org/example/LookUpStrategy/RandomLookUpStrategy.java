package org.example.LookUpStrategy;

import org.example.Entity.ParkingSpot;

import java.util.List;

public class RandomLookUpStrategy implements ParkingSpotLookUpStrategy {
    @Override
    public ParkingSpot selectSpot(List<ParkingSpot> spots) {
        for(ParkingSpot spot: spots){
            if(spot.isFree()) return spot;
        }
        return null;
    }
}
