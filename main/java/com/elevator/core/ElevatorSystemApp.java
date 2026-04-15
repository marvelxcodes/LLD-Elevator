package com.elevator.core;

import com.elevator.controller.LookControllerStrategy;
import com.elevator.model.Direction;
import com.elevator.model.ElevatorRequest;

/**
 * Main application demonstrating the elevator system.
 */
public class ElevatorSystemApp {

    public static void main(String[] args) {
        System.out.println("=== Elevator System Simulation ===\n");

        // Initialize elevator system with 3 cars
        Elevator elevator = new Elevator(3, new LookControllerStrategy());

        // Add some requests
        elevator.callElevator(new ElevatorRequest(5, Direction.UP));
        elevator.callElevator(new ElevatorRequest(2, Direction.UP));
        elevator.callElevator(new ElevatorRequest(8, Direction.DOWN));
        elevator.callElevator(new ElevatorRequest(1, Direction.UP));
        elevator.callElevator(new ElevatorRequest(10, Direction.UP));

        System.out.println("Initial state:");
        System.out.println(elevator);

        // Run simulation
        System.out.println("Processing requests...\n");
        elevator.runUntilComplete();

        System.out.println("Final state:");
        System.out.println(elevator);

        System.out.println("=== Simulation Complete ===");
    }
}
