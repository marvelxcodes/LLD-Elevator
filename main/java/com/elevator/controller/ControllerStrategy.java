package com.elevator.controller;

import com.elevator.core.ElevatorCar;
import com.elevator.model.ElevatorRequest;

import java.util.List;

/**
 * Strategy interface for elevator request processing algorithms.
 */
public interface ControllerStrategy {
    void processRequests(List<ElevatorCar> cars, List<ElevatorRequest> requests);
}
