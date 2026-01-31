package org.example.parkingLot;

import org.example.Entity.ParkingSpot;
import org.example.Entity.Vehicle;
import org.example.Ticket;
import org.example.enums.VehicleType;
import org.example.pricing.CostComputation;

import java.util.*;

public class ParkBuilding {

    private final List<ParkingLevel> levels;

    public ParkBuilding(List<ParkingLevel> levels, CostComputation costComputation){
        this.levels = levels;
    }

    Ticket allocate(Vehicle vehicle){
        for(ParkingLevel level: levels){
            System.out.println("Idhar tak toh theek hai!"+vehicle.getVehicleType());
            if(level.hasAvailability(vehicle.getVehicleType())){

                ParkingSpot spot = level.park(vehicle.getVehicleType());

                if(spot!=null){
                    Ticket ticket = new Ticket(vehicle, spot, level);
                    System.out.println("Parking allocated at spot: "+spot.getSpot_id()+", at level: "+level.getLevel()+", for your vehicle type: "+vehicle.getVehicleNumber());
                    return ticket;
//                    break;

                }else{
                    System.out.println("This spot is filled with: ");
                }


            }
        }
        throw new RuntimeException("Parking is full ");
    }

    void release(Ticket ticket){
        ticket.getLevel().unpark(ticket.getVehicle().getVehicleType(),
        ticket.getSpot());
    }

}
