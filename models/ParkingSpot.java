package parkinglot.models;


public class ParkingSpot {
    private final String spotId;
    private final VehicleSize size;
    private final boolean hasElectricCharger;
    private final Location location;
    private Vehicle parkedVehicle;
    private boolean isAvailable;

    public ParkingSpot(String spotId, VehicleSize size, Location location, boolean hasElectricCharger) {
        this.spotId = spotId;
        this.size = size;
        this.location = location;
        this.hasElectricCharger = hasElectricCharger;
        this.isAvailable = true;
        this.parkedVehicle = null;
    }
    
    // parkVehicle() and vacate() methods remain the same...
    public void parkVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isAvailable = false;
    }

    public void vacate() {
        this.parkedVehicle = null;
        this.isAvailable = true;
    }

    // Getters
    public String getSpotId() {
        return spotId;
    }

    public VehicleSize getSize() {
        return size;
    }

    public Location getLocation() {
        return location;
    }

    public boolean hasElectricCharger() {
        return hasElectricCharger;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
}