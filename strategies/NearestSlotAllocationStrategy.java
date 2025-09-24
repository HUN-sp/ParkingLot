package parkinglot.strategies;

import parkinglot.gates.EntryGate;
import parkinglot.models.*;

public class NearestSlotAllocationStrategy implements SlotAllocationStrategy {

    @Override
    public ParkingSpot findSpot(ParkingLot parkingLot, Vehicle vehicle, EntryGate entryGate) {
        ParkingSpot bestSpot = null;
        int minDistance = Integer.MAX_VALUE;
        
        Location gateLocation = entryGate.getLocation();

        for (ParkingFloor floor : parkingLot.getFloors()) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.isAvailable() && canVehicleFit(vehicle, spot)) {
                    // Check for electric charger if the vehicle needs one
                    if (vehicle.isElectric() && !spot.hasElectricCharger()) {
                        continue; // Skip non-electric spots for electric vehicles
                    }
                    
                    int distance = Location.calculateDistance(gateLocation, spot.getLocation());
                    if (distance < minDistance) {
                        minDistance = distance;
                        bestSpot = spot;
                    }
                }
            }
        }
        return bestSpot;
    }
    
    private boolean canVehicleFit(Vehicle vehicle, ParkingSpot spot) {
        VehicleSize spotSize = spot.getSize();
        switch (vehicle.getSize()) {
            case SMALL: 
                return spotSize == VehicleSize.SMALL || spotSize == VehicleSize.MEDIUM || spotSize == VehicleSize.LARGE;
            case MEDIUM: 
                return spotSize == VehicleSize.MEDIUM || spotSize == VehicleSize.LARGE;
            case LARGE: 
                return spotSize == VehicleSize.LARGE;
            default:
                return false;
        }
    }

   
}