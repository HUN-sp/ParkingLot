package parkinglot.strategies;

import parkinglot.gates.EntryGate;
import parkinglot.models.ParkingLot;
import parkinglot.models.ParkingSpot;
import parkinglot.models.Vehicle;

/**
 * Interface updated to accept the EntryGate to know where the vehicle is entering from.
 */
public interface SlotAllocationStrategy {
    ParkingSpot findSpot(ParkingLot parkingLot, Vehicle vehicle, EntryGate entryGate);
}
