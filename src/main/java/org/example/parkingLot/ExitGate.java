package org.example.parkingLot;

import org.example.Ticket;
import org.example.payment.Payment;
import org.example.pricing.CostComputation;

public class ExitGate {

    private final CostComputation costComputation;
    public  ExitGate(CostComputation costComputation){
        this.costComputation = costComputation;
    }

    public void completeExit(ParkBuilding building, Ticket ticket, Payment payment){

        double amount = calculatePrice(ticket);
        boolean success = payment.pay(amount);
        if(!success){
            throw new RuntimeException("Payment failed");
        }

        building.release(ticket);
        System.out.println("Exit successful");


    }

    double calculatePrice(Ticket ticket){
        return costComputation.compute(ticket);
    }
}
