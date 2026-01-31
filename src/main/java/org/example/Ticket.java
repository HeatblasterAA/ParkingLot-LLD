package org.example;

import org.example.Entity.ParkingSpot;
import org.example.Entity.Vehicle;
import org.example.parkingLot.ParkingLevel;

import java.time.LocalDateTime;

public class Ticket {
    private final ParkingSpot spot;
    private final LocalDateTime entryTime;
    private final Vehicle vehicle;
    private final ParkingLevel level;
//    public ParkingLevel getLevel;

    public Ticket( Vehicle vehicle, ParkingSpot spot,ParkingLevel level) {
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
        this.vehicle = vehicle;
        this.level = level;
//        this.Level = Level;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public LocalDateTime getTime() {
        return entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingLevel getLevel() {
        return level;
    }

}
