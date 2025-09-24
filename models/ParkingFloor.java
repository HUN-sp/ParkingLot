package parkinglot.models;


import java.util.ArrayList;
import java.util.List;

/**
 * Updated to initialize spots with the new VehicleSize and Location.
 */
public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSpot> spots;

    public ParkingFloor(int floorNumber, int numSmall, int numMedium, int numLarge, int numElectric) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>();
        initializeSpots(numSmall, numMedium, numLarge, numElectric);
    }

    private void initializeSpots(int numSmall, int numMedium, int numLarge, int numElectric) {
        int currentDistance = 1;
        // Simple initialization logic with location
        for (int i = 1; i <= numSmall; i++) {
            spots.add(new ParkingSpot("F" + floorNumber + "-S" + i, VehicleSize.SMALL, new Location(floorNumber, currentDistance++), numElectric-- > 0));
        }
        for (int i = 1; i <= numMedium; i++) {
            spots.add(new ParkingSpot("F" + floorNumber + "-M" + i, VehicleSize.MEDIUM, new Location(floorNumber, currentDistance++), numElectric-- > 0));
        }
        for (int i = 1; i <= numLarge; i++) {
            spots.add(new ParkingSpot("F" + floorNumber + "-L" + i, VehicleSize.LARGE, new Location(floorNumber, currentDistance++), numElectric-- > 0));
        }
    }
    
    // Getters
    public List<ParkingSpot> getSpots() {
        return spots;
    }
}