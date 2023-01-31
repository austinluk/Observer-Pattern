package model;

import java.util.LinkedList;

public abstract class Subject {
    private LinkedList<Observer> observers;

    // EFFECTS: constructs subject with empty list of observers
    public Subject() {
        observers = new LinkedList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds observer if not already in list of observers
    public void addObserver(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes observer from list of observers
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    // EFFECTS: notifies observers
    public void notifyObservers(Object object) {
        for (Observer o : observers) {
            o.update(this, object);
        }
    }
}


