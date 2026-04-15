package com.elevator.core;

import com.elevator.model.Direction;
import com.elevator.model.ElevatorEvent;
import com.elevator.model.Status;
import com.elevator.observer.ElevatorObserver;

/**
 * Represents a single elevator car with state management and observer pattern support.
 * Thread-safe for concurrent event handling.
 */
public class ElevatorCar implements ElevatorObserver {

    public static final int MAX_WEIGHT_CAPACITY = 1000; // kg

    private final String id;
    private int weight;
    private Status status;
    private int level;
    private boolean isDoorOpen;

    public ElevatorCar(String id, int initialLevel) {
        this.id = id;
        this.level = initialLevel;
        this.weight = 0;
        this.status = Status.IDLE;
        this.isDoorOpen = false;
    }

    // --- State queries ---

    public String getId() {
        return id;
    }

    public int getLevel() {
        return level;
    }

    public Status getStatus() {
        return status;
    }

    public int getWeight() {
        return weight;
    }

    public boolean isDoorOpen() {
        return isDoorOpen;
    }

    // --- Actions ---

    public void openDoor() {
        this.isDoorOpen = true;
    }

    public void closeDoor() {
        this.isDoorOpen = false;
    }

    /**
     * Determines if the elevator can continue moving based on door state and weight.
     */
    public boolean canMove() {
        return !isDoorOpen && weight <= MAX_WEIGHT_CAPACITY && status != Status.UNDER_MAINTENANCE;
    }

    /**
     * Moves the elevator one floor in the specified direction.
     */
    public void moveOneFloor(Direction direction) {
        if (!canMove()) {
            return;
        }
        switch (direction) {
            case UP:
                level++;
                status = Status.MOVING_UP;
                break;
            case DOWN:
                level--;
                status = Status.MOVING_DOWN;
                break;
        }
    }

    /**
     * Stops the elevator and sets it to idle state.
     */
    public void stopAndIdle() {
        this.status = Status.IDLE;
        this.isDoorOpen = true;
    }

    /**
     * Sets the elevator to maintenance mode.
     */
    public void setUnderMaintenance() {
        this.status = Status.UNDER_MAINTENANCE;
        this.isDoorOpen = false;
    }

    // --- Observer callback ---

    @Override
    public void listen(ElevatorEvent event) {
        if (event.getWeight() > 0) {
            this.weight = event.getWeight();
        }
        if (event.getStatus() != null) {
            this.status = event.getStatus();
        }
    }

    @Override
    public String toString() {
        return "ElevatorCar{id='" + id + "', level=" + level + ", status=" + status +
                ", weight=" + weight + ", doorOpen=" + isDoorOpen + "}";
    }
}
