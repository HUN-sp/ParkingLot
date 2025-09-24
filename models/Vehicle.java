package parkinglot.models;

public class Vehicle {
    private final String licensePlate;
    private final VehicleSize size;
    private final boolean isElectric;

    public Vehicle(String licensePlate, VehicleSize size, boolean isElectric) {
        this.licensePlate = licensePlate;
        this.size = size;
        this.isElectric = isElectric;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleSize getSize() {
        return size;
    }

    public boolean isElectric() {
        return isElectric;
    }
}