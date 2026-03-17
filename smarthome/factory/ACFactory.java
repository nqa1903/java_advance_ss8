package smarthome.factory;

import smarthome.model.AirConditioner;

public class ACFactory extends DeviceFactory {
    public Device createDevice() { return new AirConditioner(); }
}