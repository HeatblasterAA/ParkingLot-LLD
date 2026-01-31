package org.example.parkingLot;

import org.example.Entity.Vehicle;
import org.example.Ticket;

public class EntryGate {

    public Ticket enter(ParkBuilding building, Vehicle vehicle){
        return building.allocate(vehicle);
    }
}
