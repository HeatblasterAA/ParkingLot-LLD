package org.example.pricing;

import org.example.Ticket;

public class CostComputation {

    private final PriceStrategy priceStrategy;

    public CostComputation(PriceStrategy priceStrategy){
        this.priceStrategy = priceStrategy;

    }

    public double compute(Ticket ticket){
        return priceStrategy.calculate(ticket);
    }
}
