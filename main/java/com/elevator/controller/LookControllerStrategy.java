package com.elevator.controller;

import com.elevator.core.ElevatorCar;
import com.elevator.model.Direction;
import com.elevator.model.ElevatorRequest;
import com.elevator.model.Status;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * LOOK (SCAN) algorithm implementation for elevator control.
 * Processes requests by moving in one direction, serving all requests in that direction,
 * then reversing direction when no more requests exist ahead.
 */
public class LookControllerStrategy implements ControllerStrategy {

    @Override
    public void processRequests(List<ElevatorCar> cars, List<ElevatorRequest> requests) {
        if (cars.isEmpty() || requests.isEmpty()) {
            return;
        }

        List<ElevatorRequest> pendingRequests = new ArrayList<>(requests);

        for (ElevatorRequest request : pendingRequests) {
            Optional<ElevatorCar> bestCar = findBestCar(cars, request);
            bestCar.ifPresent(car -> moveCarToRequest(car, request));
            requests.remove(request);
        }
    }

    /**
     * Finds the most suitable car to handle a given request using LOOK algorithm logic.
     */
    private Optional<ElevatorCar> findBestCar(List<ElevatorCar> cars, ElevatorRequest request) {
        return cars.stream()
                .filter(car -> car.getStatus() != Status.UNDER_MAINTENANCE)
                .min((car1, car2) -> {
                    int dist1 = Math.abs(car1.getLevel() - request.getLevel());
                    int dist2 = Math.abs(car2.getLevel() - request.getLevel());
                    return Integer.compare(dist1, dist2);
                });
    }

    /**
     * Moves a car to the request level floor by floor.
     */
    private void moveCarToRequest(ElevatorCar car, ElevatorRequest request) {
        Direction direction = determineDirection(car, request);

        while (car.getLevel() != request.getLevel() && car.canMove()) {
            car.moveOneFloor(direction);
        }

        if (car.getLevel() == request.getLevel()) {
            car.stopAndIdle();
        }
    }

    /**
     * Determines the direction a car should move to reach the request level.
     */
    private Direction determineDirection(ElevatorCar car, ElevatorRequest request) {
        if (request.getLevel() > car.getLevel()) {
            return Direction.UP;
        } else if (request.getLevel() < car.getLevel()) {
            return Direction.DOWN;
        }
        return Direction.UP;
    }
}
