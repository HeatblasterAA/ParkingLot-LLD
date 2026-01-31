package org.example;

import org.example.Entity.ParkingSpot;
import org.example.Entity.Vehicle;
import org.example.LookUpStrategy.ParkingSpotLookUpStrategy;
import org.example.LookUpStrategy.RandomLookUpStrategy;
import org.example.enums.VehicleType;
import org.example.parkingLot.*;
import org.example.payment.CashPayment;
import org.example.pricing.CostComputation;
import org.example.pricing.FixedPriceStrategy;
import org.example.spotManagers.FourWheelerSpotManager;
import org.example.spotManagers.ParkingSpotManager;
import org.example.spotManagers.TwoWheelerSpotManager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLotClient {

    public static  void main(String args[]){
        ParkingSpotLookUpStrategy strategy = new RandomLookUpStrategy();

        Map<VehicleType, ParkingSpotManager> levelOneManagers = new HashMap<>();
        levelOneManagers.put(VehicleType.TWO_WHEELERS,
                new TwoWheelerSpotManager(List.of(new ParkingSpot("L1-S1"),
                        new ParkingSpot("L1-S2")), strategy));

        levelOneManagers.put(VehicleType.FOUR_WHEELERS,
                new FourWheelerSpotManager(List.of(new ParkingSpot("L1-S3")), strategy));

        ParkingLevel level1 = new ParkingLevel(
                1, levelOneManagers
        );

        Map<VehicleType, ParkingSpotManager> levelTwoManagers = new HashMap<>();
        levelTwoManagers.put(VehicleType.TWO_WHEELERS,
                new TwoWheelerSpotManager(List.of(new ParkingSpot("L2-S1")), strategy));

        levelTwoManagers.put(VehicleType.FOUR_WHEELERS,
                new FourWheelerSpotManager(List.of(new ParkingSpot("L2-S2"),
                        new ParkingSpot("L2-S3")), strategy));


        ParkingLot parkingLot = getParkingLot(levelTwoManagers, level1);


        Vehicle bike = new Vehicle("BIKE-101", VehicleType.TWO_WHEELERS);
        Vehicle car = new Vehicle("CAR-201", VehicleType.FOUR_WHEELERS);

        Ticket t1 = parkingLot.vehicleArrives(bike);
        Ticket t2 = parkingLot.vehicleArrives(car);

        parkingLot.vehicleExits(t1, new CashPayment());
        parkingLot.vehicleExits(t2, new CashPayment());

    }

    private static ParkingLot getParkingLot(Map<VehicleType, ParkingSpotManager> levelTwoManagers, ParkingLevel level1) {
        ParkingLevel level2 = new ParkingLevel(
                2, levelTwoManagers
        );

        ParkBuilding parkingBuilding =
                new ParkBuilding(
                        List.of(level1, level2),
                        new CostComputation(new FixedPriceStrategy())
                );

        ParkingLot parkingLot = new ParkingLot(
                parkingBuilding,
                new EntryGate(),
                new ExitGate(new CostComputation(new FixedPriceStrategy()))
        );
        return parkingLot;
    }
}
