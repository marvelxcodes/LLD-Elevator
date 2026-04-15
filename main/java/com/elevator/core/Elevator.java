package com.elevator.core;

import com.elevator.controller.ControllerStrategy;
import com.elevator.model.ElevatorRequest;
import com.elevator.observer.Sensor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Main elevator system that manages cars, requests, and the control strategy.
 * Acts as the facade for the entire elevator system.
 */
public class Elevator {

    private final List<ElevatorCar> cars;
    private ControllerStrategy strategy;
    private final List<ElevatorRequest> requests;
    private final Sensor sensor;

    public Elevator(int numberOfCars, ControllerStrategy strategy) {
        this.cars = new ArrayList<>();
        this.requests = new ArrayList<>();
        this.strategy = strategy;
        this.sensor = new Sensor();

        for (int i = 0; i < numberOfCars; i++) {
            ElevatorCar car = new ElevatorCar("Car-" + (i + 1), 0);
            cars.add(car);
            sensor.attach(car);
        }
    }

    // --- Getters ---

    public List<ElevatorCar> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public List<ElevatorRequest> getRequests() {
        return Collections.unmodifiableList(requests);
    }

    public ControllerStrategy getStrategy() {
        return strategy;
    }

    public void setStrategy(ControllerStrategy strategy) {
        this.strategy = strategy;
    }

    public Sensor getSensor() {
        return sensor;
    }

    // --- Operations ---

    /**
     * Adds a new elevator request to the queue.
     */
    public void callElevator(ElevatorRequest request) {
        requests.add(request);
    }

    /**
     * Executes one simulation step: processes all pending requests using the current strategy.
     */
    public void step() {
        if (strategy != null && !requests.isEmpty()) {
            strategy.processRequests(cars, requests);
        }
    }

    /**
     * Runs the simulation until all requests are processed.
     */
    public void runUntilComplete() {
        while (!requests.isEmpty()) {
            step();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Elevator System State:\n");
        for (ElevatorCar car : cars) {
            sb.append("  ").append(car).append("\n");
        }
        sb.append("  Pending requests: ").append(requests.size()).append("\n");
        return sb.toString();
    }
}
