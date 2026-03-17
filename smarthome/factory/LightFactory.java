package smarthome.factory;

import smarthome.model.Light;

public class LightFactory extends DeviceFactory {
    public Device createDevice() { return new Light(); }
}