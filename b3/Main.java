package b3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        RemoteControl remote = new RemoteControl();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Gán command");
            System.out.println("2. Nhấn nút");
            System.out.println("3. Undo");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số nút: ");
                    int slot = sc.nextInt();

                    System.out.println("Chọn command:");
                    System.out.println("1. Bật đèn");
                    System.out.println("2. Tắt đèn");
                    System.out.println("3. Bật quạt");
                    System.out.println("4. Tắt quạt");
                    System.out.println("5. Set nhiệt độ điều hòa");

                    int cmdType = sc.nextInt();
                    Command command = null;

                    switch (cmdType) {
                        case 1: command = new LightOnCommand(light); break;
                        case 2: command = new LightOffCommand(light); break;
                        case 3: command = new FanOnCommand(fan); break;
                        case 4: command = new FanOffCommand(fan); break;
                        case 5:
                            System.out.print("Nhập nhiệt độ: ");
                            int temp = sc.nextInt();
                            command = new ACSetTemperatureCommand(ac, temp);
                            break;
                        default:
                            System.out.println("Sai lựa chọn!");
                            continue;
                    }

                    remote.setCommand(slot, command);
                    break;

                case 2:
                    System.out.print("Nhấn nút số: ");
                    int press = sc.nextInt();
                    remote.pressButton(press);
                    break;

                case 3:
                    remote.undo();
                    break;

                case 4:
                    System.out.println("Thoát...");
                    return;

                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}