package com.elevator.observer;

import com.elevator.model.ElevatorEvent;
import com.elevator.model.Status;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Sensor that monitors elevator state changes and notifies registered observers.
 * Implements thread-safe observer management.
 */
public class Sensor {

    private final List<ElevatorObserver> observers = new CopyOnWriteArrayList<>();

    public void attach(ElevatorObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Observer cannot be null");
        }
        observers.add(observer);
    }

    public void detach(ElevatorObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(ElevatorEvent event) {
        for (ElevatorObserver observer : observers) {
            observer.listen(event);
        }
    }

    /**
     * Triggers a weight change event.
     */
    public void changeWeight(int newWeight) {
        ElevatorEvent event = new ElevatorEvent(0, newWeight, null);
        notifyObservers(event);
    }

    /**
     * Triggers a status change event.
     */
    public void triggerStatusChange(Status newStatus) {
        ElevatorEvent event = new ElevatorEvent(0, 0, newStatus);
        notifyObservers(event);
    }
}
