package smarthome.factory;

import smarthome.model.Fan;

public class FanFactory extends DeviceFactory {
    public Device createDevice() { return new Fan(); }
}