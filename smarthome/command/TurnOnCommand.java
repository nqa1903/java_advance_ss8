package smarthome.command;

import smarthome.model.Device;

public class TurnOnCommand implements Command {
    private Device device;

    public TurnOnCommand(Device d) { this.device = d; }

    public void execute() { device.turnOn(); }
}