package parkinglot;

import parkinglot.gates.EntryGate;
import parkinglot.gates.ExitGate;
import parkinglot.models.*;
import parkinglot.strategies.HourlyPricingStrategy;
import parkinglot.strategies.NearestSlotAllocationStrategy;

import java.util.ArrayList;
import java.util.List;

public class ParkingLotSystem {
    public static void main(String[] args) {
        List<ParkingFloor> floors = new ArrayList<>();
        floors.add(new ParkingFloor(0, 5, 5, 0, 3));
        floors.add(new ParkingFloor(1, 5, 5, 0, 3));

        ParkingLot.initialize(floors, new NearestSlotAllocationStrategy(), new HourlyPricingStrategy());

        EntryGate entryGate1 = new EntryGate(1, new Location(0, 0));
        EntryGate entryGate2 = new EntryGate(2, new Location(0, 10)); 
        
        ExitGate exitGate1 = new ExitGate(1);
        
        System.out.println("Parking Lot System Initialized\n");

        System.out.println("Car 1 entering from Gate 1");
        Vehicle car1 = new Vehicle("CAR-001", VehicleSize.MEDIUM, false);
        Ticket ticket1 = entryGate1.generateTicket(car1); 
        System.out.println("--------------------");
        
        System.out.println("Motorcycle 1 entering from Gate 2");
        Vehicle motorcycle1 = new Vehicle("MOTO-001", VehicleSize.SMALL, true);
        Ticket ticket2 = entryGate2.generateTicket(motorcycle1);
        System.out.println("--------------------");

        System.out.println("Car 2 entering from Gate 1");
        Vehicle car2 = new Vehicle("CAR-002", VehicleSize.MEDIUM, true);
        Ticket ticket3 = entryGate1.generateTicket(car2);
        System.out.println("--------------------");
    }
}