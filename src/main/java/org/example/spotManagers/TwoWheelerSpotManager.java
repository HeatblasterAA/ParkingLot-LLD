package org.example.spotManagers;

import org.example.Entity.ParkingSpot;
import org.example.LookUpStrategy.ParkingSpotLookUpStrategy;

import java.util.List;

public class TwoWheelerSpotManager extends ParkingSpotManager{

    public TwoWheelerSpotManager(List<ParkingSpot> spots, ParkingSpotLookUpStrategy strategy){
        super(spots,strategy );
    }
}
