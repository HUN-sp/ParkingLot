package parkinglot.strategies;

import parkinglot.models.Ticket;

/**
 * Interface for the strategy to calculate parking fees.
 */
public interface PricingStrategy {
    double calculatePrice(Ticket ticket);
}
