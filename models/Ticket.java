package parkinglot.models;

import java.time.LocalDateTime;

/**
 * Represents a ticket issued to a customer upon entry.
 */
public class Ticket {
    private final String ticketId;
    private final LocalDateTime entryTime;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private LocalDateTime exitTime;
    private TicketStatus status;
    private double amountPaid;

    public Ticket(Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketId = vehicle.getLicensePlate() + "_" + System.currentTimeMillis();
        this.entryTime = LocalDateTime.now();
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.status = TicketStatus.ACTIVE;
    }

    // Getters
    public String getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }
    
    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }
    
    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public double getAmountPaid() {
        return amountPaid;
    }
    
    // Setters
    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }
    
    public void setStatus(TicketStatus status) {
        this.status = status;
    }
    
    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }
}
