package org.example.parkingLot;

import org.example.Entity.Vehicle;
import org.example.Ticket;
import org.example.payment.Payment;

public class ParkingLot {

    private final ParkBuilding building;
    private final EntryGate entryGate;
    private final ExitGate exitGate;

    public ParkingLot(ParkBuilding building, EntryGate entryGate, ExitGate exitGate){
        this.building = building;
        this.entryGate = entryGate;
        this.exitGate = exitGate;

    }

    public Ticket vehicleArrives(Vehicle vehicle){
        return entryGate.enter(building, vehicle);
    }

    public void vehicleExits(Ticket ticket, Payment payment){
        exitGate.completeExit(building, ticket, payment);
    }
}
