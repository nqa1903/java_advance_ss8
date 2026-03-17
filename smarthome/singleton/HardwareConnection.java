package smarthome.singleton;

public class HardwareConnection {
    private static HardwareConnection instance;

    private HardwareConnection() {}

    public static HardwareConnection getInstance() {
        if (instance == null) {
            instance = new HardwareConnection();
            System.out.println("Kết nối phần cứng thành công!");
        }
        return instance;
    }
}