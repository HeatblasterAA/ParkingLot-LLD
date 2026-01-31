package org.example.pricing;

import org.example.Ticket;

public interface PriceStrategy {

    double calculate(Ticket ticket);
}
