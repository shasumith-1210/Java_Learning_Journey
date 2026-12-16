// Topic - 10 : Smart Device Controller

/*
 * SMART DEVICE CONTROLLER
 *
 * This program uses an interface as a common contract
 * for controlling different smart devices.
 */

interface SmartDevice {
    void turnOn();
    void turnOff();
}

class SmartLight implements SmartDevice {
    public void turnOn() {
        System.out.println("Smart light turned on");
    }

    public void turnOff() {
        System.out.println("Smart light turned off");
    }
}

class SmartFan implements SmartDevice {
    public void turnOn() {
        System.out.println("Smart fan started");
    }

    public void turnOff() {
        System.out.println("Smart fan stopped");
    }
}

public class SmartDeviceController {
    public static void main(String[] args) {
        // Controlling Different Devices Uniformly
        SmartDevice[] devices = {new SmartLight(), new SmartFan()};
        for (SmartDevice device : devices) {
            device.turnOn();
            device.turnOff();
        }
    }
}
