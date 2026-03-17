package smarthome.model;

import smarthome.observer.*;

import java.util.*;

public class AirConditioner implements Device, Subject {
    private int temperature = 25;
    private List<Observer> observers = new ArrayList<>();

    public void turnOn() { System.out.println("Điều hòa: Bật"); }
    public void turnOff() { System.out.println("Điều hòa: Tắt"); }

    public void setTemperature(int t) {
        this.temperature = t;
        System.out.println("Điều hòa: Nhiệt độ = " + t);
        notifyObservers();
    }

    public int getTemperature() { return temperature; }

    public void attach(Observer o) { observers.add(o); }
    public void detach(Observer o) { observers.remove(o); }

    public void notifyObservers() {
        for (Observer o : observers) o.update(temperature);
    }
}