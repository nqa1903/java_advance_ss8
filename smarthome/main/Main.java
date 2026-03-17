package smarthome.main;

import smarthome.singleton.*;
import smarthome.model.*;
import smarthome.factory.*;
import smarthome.command.*;
import smarthome.adapter.*;
import smarthome.facade.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Singleton
        HardwareConnection.getInstance();

        // Factory
        DeviceFactory lightF = new LightFactory();
        DeviceFactory fanF = new FanFactory();
        DeviceFactory acF = new ACFactory();

        Light light = (Light) lightF.createDevice();
        Fan fan = (Fan) fanF.createDevice();
        AirConditioner ac = (AirConditioner) acF.createDevice();

        // Observer
        ac.attach(fan);

        // Adapter
        TemperatureSensor sensor =
                new ThermometerAdapter(new OldThermometer());

        // Facade
        SmartHomeFacade facade = new SmartHomeFacade(light, fan, ac);

        while (true) {
            System.out.println("\n=== SMART HOME CONTROL ===");
            System.out.println("1. Bật/tắt thiết bị");
            System.out.println("2. Điều chỉnh nhiệt độ");
            System.out.println("3. Xem nhiệt độ");
            System.out.println("4. Chế độ ngủ");
            System.out.println("5. Rời nhà");
            System.out.println("0. Thoát");

            int c = sc.nextInt();

            switch (c) {
                case 1:
                    System.out.println("1.Light 2.Fan 3.AC");
                    int d = sc.nextInt();

                    Device device = (d==1)?light:(d==2)?fan:ac;

                    System.out.println("1.ON 2.OFF");
                    int act = sc.nextInt();

                    Command cmd = (act==1)?
                            new TurnOnCommand(device):
                            new TurnOffCommand(device);

                    cmd.execute();
                    break;

                case 2:
                    System.out.print("Nhập nhiệt độ: ");
                    int t = sc.nextInt();
                    ac.setTemperature(t);
                    break;

                case 3:
                    System.out.println("Temp: " +
                            sensor.getTemperatureCelsius());
                    break;

                case 4:
                    facade.sleepMode();
                    break;

                case 5:
                    facade.leaveHomeMode();
                    break;

                case 0:
                    return;
            }
        }
    }
}