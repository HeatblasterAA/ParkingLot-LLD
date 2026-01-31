package org.example.pricing;

import org.example.Ticket;

public class FixedPriceStrategy implements  PriceStrategy {

    public double calculate(Ticket ticket){
        return 100;
    }
}
