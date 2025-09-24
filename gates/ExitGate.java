package parkinglot.gates;

import parkinglot.models.ParkingLot;
import parkinglot.models.Ticket;
import parkinglot.models.TicketStatus;

import java.time.LocalDateTime;

/**
 * Represents an exit gate that handles vehicle exit and payment processing.
 */
public class ExitGate {
    private final int gateId;
    private final ParkingLot parkingLot = ParkingLot.getInstance();

    public ExitGate(int gateId) {
        this.gateId = gateId;
    }

    public double processExit(Ticket ticket) {
        System.out.println("Gate " + gateId + ": Processing exit for ticket " + ticket.getTicketId());
        
        ticket.setExitTime(LocalDateTime.now());
        
        double amount = parkingLot.getPricingStrategy().calculatePrice(ticket);
        System.out.println("Please pay: $" + String.format("%.2f", amount));

        // Assuming payment is successful
        ticket.setAmountPaid(amount);
        ticket.setStatus(TicketStatus.PAID);
        
        ticket.getParkingSpot().vacate();
        System.out.println("Thank you for visiting! Spot " + ticket.getParkingSpot().getSpotId() + " is now free.");
        
        return amount;
    }
}
