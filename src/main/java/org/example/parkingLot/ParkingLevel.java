package org.example.parkingLot;

import org.example.Entity.ParkingSpot;
import org.example.enums.VehicleType;
import org.example.spotManagers.ParkingSpotManager;

import java.util.Map;

public class ParkingLevel {

    private final int level;
    private final Map<VehicleType, ParkingSpotManager> managers;

    public ParkingLevel(int level, Map<VehicleType, ParkingSpotManager> managers){
        this.level = level;
        this.managers = managers;

    }

    public boolean hasAvailability(VehicleType vehicleType){
        ParkingSpotManager manager = managers.get(vehicleType);

       return manager!=null && manager.hasFreeSpot();
    }

    public ParkingSpot park(VehicleType vehicleType){
        ParkingSpotManager manager= managers.get(vehicleType);
        if(manager==null){
            throw new IllegalArgumentException("No parking space for vehicle type: "+vehicleType);

        }

        return manager.park();
    }

    public void unpark(VehicleType vehicleType, ParkingSpot spot){
        ParkingSpotManager manager = managers.get(vehicleType);

        if(manager!=null){
            manager.unPark(spot);

        }

    }

    public int getLevel(){
        return level;
    }
}
