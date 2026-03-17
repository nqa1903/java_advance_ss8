package smarthome.facade;

import smarthome.model.*;

public class SmartHomeFacade {
    private Light light;
    private Fan fan;
    private AirConditioner ac;

    public SmartHomeFacade(Light l, Fan f, AirConditioner a) {
        this.light = l;
        this.fan = f;
        this.ac = a;
    }

    public void sleepMode() {
        light.turnOff();
        ac.setTemperature(28);
        fan.low();
    }

    public void leaveHomeMode() {
        light.turnOff();
        fan.turnOff();
        ac.turnOff();
    }
}