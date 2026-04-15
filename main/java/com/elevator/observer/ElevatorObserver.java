package com.elevator.observer;

import com.elevator.model.ElevatorEvent;

/**
 * Observer interface for receiving elevator events from the sensor system.
 */
public interface ElevatorObserver {
    void listen(ElevatorEvent event);
}
