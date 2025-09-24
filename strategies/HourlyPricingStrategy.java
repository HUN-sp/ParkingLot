package parkinglot.strategies;

import parkinglot.models.Ticket;
import parkinglot.models.VehicleSize; 
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * A strategy that charges based on the number of hours parked.
 * UPDATED to use VehicleSize instead of VehicleType.
 */
public class HourlyPricingStrategy implements PricingStrategy {

    // Renamed rates for clarity
    private static final double SMALL_VEHICLE_RATE = 2.0;
    private static final double MEDIUM_VEHICLE_RATE = 4.0;
    private static final double LARGE_VEHICLE_RATE = 6.0;

    @Override
    public double calculatePrice(Ticket ticket) {
        LocalDateTime entryTime = ticket.getEntryTime();
        LocalDateTime exitTime = ticket.getExitTime();
        
        if(exitTime == null) {
            exitTime = LocalDateTime.now();
        }

        Duration duration = Duration.between(entryTime, exitTime);
        long hours = duration.toHours() + (duration.toMinutesPart() > 0 ? 1 : 0);
        if(hours == 0) hours = 1;

        // *** THIS IS THE MAIN CHANGE ***
        // We now get the size of the vehicle, not the type.
        VehicleSize vehicleSize = ticket.getVehicle().getSize();
        double rate;

        switch (vehicleSize) {
            case SMALL:
                rate = SMALL_VEHICLE_RATE;
                break;
            case MEDIUM:
                rate = MEDIUM_VEHICLE_RATE;
                break;
            case LARGE:
                rate = LARGE_VEHICLE_RATE;
                break;
            default:
                throw new IllegalArgumentException("Unsupported vehicle size: " + vehicleSize);
        }

        return hours * rate;
    }
}