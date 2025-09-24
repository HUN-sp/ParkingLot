package parkinglot.gates;

import parkinglot.models.*;

public class EntryGate {
    private final int gateId;
    private final Location location;
    private final ParkingLot parkingLot = ParkingLot.getInstance();

    public EntryGate(int gateId, Location location) {
        this.gateId = gateId;
        this.location = location;
    }

    public Ticket generateTicket(Vehicle vehicle) {
        System.out.println("Gate " + gateId + ": Processing entry for vehicle " + vehicle.getLicensePlate());

        // The strategy now needs the gate to calculate the nearest spot
        ParkingSpot spot = parkingLot.getSlotAllocationStrategy().findSpot(parkingLot, vehicle, this);

        if (spot == null) {
            System.out.println("Sorry, the parking lot is full for your vehicle type.");
            return null;
        }

        spot.parkVehicle(vehicle);
        Ticket ticket = new Ticket(vehicle, spot);
        
        System.out.println("Vehicle parked at Floor: " + spot.getLocation().getFloor() + ", Spot: " + spot.getSpotId());
        System.out.println("Ticket issued: " + ticket.getTicketId());
        
        return ticket;
    }

    public Location getLocation() {
        return location;
    }
}