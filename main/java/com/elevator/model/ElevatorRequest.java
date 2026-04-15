package com.elevator.model;

/**
 * Immutable value object representing a request to call an elevator.
 */
public final class ElevatorRequest implements Comparable<ElevatorRequest> {

    private final int level;
    private final Direction direction;

    public ElevatorRequest(int level, Direction direction) {
        this.level = level;
        this.direction = direction;
    }

    public int getLevel() {
        return level;
    }

    public Direction getDirection() {
        return direction;
    }

    /**
     * Requests are compared by their level for priority queue ordering.
     */
    @Override
    public int compareTo(ElevatorRequest other) {
        return Integer.compare(this.level, other.level);
    }

    @Override
    public String toString() {
        return "ElevatorRequest{level=" + level + ", direction=" + direction + "}";
    }
}
