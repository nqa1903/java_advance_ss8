package smarthome.command;

import smarthome.model.Device;

public class TurnOffCommand implements Command {
    private Device device;

    public TurnOffCommand(Device d) { this.device = d; }

    public void execute() { device.turnOff(); }
}