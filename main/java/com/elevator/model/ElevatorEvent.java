package com.elevator.model;

/**
 * Immutable value object representing an elevator event from the sensor system.
 */
public final class ElevatorEvent {

    private final int level;
    private final int weight;
    private final Status status;

    public ElevatorEvent(int level, int weight, Status status) {
        this.level = level;
        this.weight = weight;
        this.status = status;
    }

    public int getLevel() {
        return level;
    }

    public int getWeight() {
        return weight;
    }

    public Status getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "ElevatorEvent{level=" + level + ", weight=" + weight + ", status=" + status + "}";
    }
}
