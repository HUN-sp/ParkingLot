package parkinglot.models;

import parkinglot.strategies.PricingStrategy;
import parkinglot.strategies.SlotAllocationStrategy;
import java.util.List;

/**
 * The main controller class for the parking lot system (Singleton).
 */
public class ParkingLot {
    private static ParkingLot instance;
    private final List<ParkingFloor> floors;
    private final SlotAllocationStrategy slotAllocationStrategy;
    private final PricingStrategy pricingStrategy;

    private ParkingLot(List<ParkingFloor> floors, SlotAllocationStrategy slotAllocationStrategy, PricingStrategy pricingStrategy) {
        this.floors = floors;
        this.slotAllocationStrategy = slotAllocationStrategy;
        this.pricingStrategy = pricingStrategy;
    }

    public static synchronized void initialize(List<ParkingFloor> floors, SlotAllocationStrategy slotAllocationStrategy, PricingStrategy pricingStrategy) {
        if (instance == null) {
            instance = new ParkingLot(floors, slotAllocationStrategy, pricingStrategy);
        }
    }

    public static synchronized ParkingLot getInstance() {
        if (instance == null) {
            throw new IllegalStateException("ParkingLot is not initialized. Call initialize() first.");
        }
        return instance;
    }

    // Getters
    public List<ParkingFloor> getFloors() {
        return floors;
    }

    public SlotAllocationStrategy getSlotAllocationStrategy() {
        return slotAllocationStrategy;
    }

    public PricingStrategy getPricingStrategy() {
        return pricingStrategy;
    }
}
