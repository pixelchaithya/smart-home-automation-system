
import java.util.ArrayList;

public class SmartHomeManager {

    // Stores all smart devices
    private ArrayList<SmartDevice> devices;

    // Constructor: initializes the devices
    public SmartHomeManager() {

        devices = new ArrayList<>();

        devices.add(new Light(1, "Living Room Light"));
        devices.add(new Fan(2, "Bedroom Fan"));
        devices.add(new AirConditioner(3, "Hall AC"));
        devices.add(new SecuritySystem(4, "Main Door Security"));
    }

    // Display all available devices
    public void displayDevices() {

        System.out.println("\n========== AVAILABLE DEVICES ==========");

        for (SmartDevice device : devices) {
            System.out.println(
                "ID: " + device.getDeviceId()
                + " | Name: " + device.getDeviceName()
            );
        }
    }

    // Find a device using its ID
    public SmartDevice findDevice(int id) {

        for (SmartDevice device : devices) {

            if (device.getDeviceId() == id) {
                return device;
            }
        }

        return null;
    }

    // Turn ON a selected device
    public void turnDeviceOn(int id) {

        SmartDevice device = findDevice(id);

        if (device != null) {
            device.turnOn();
        } else {
            System.out.println("Device not found!");
        }
    }

    // Turn OFF a selected device
    public void turnDeviceOff(int id) {

        SmartDevice device = findDevice(id);

        if (device != null) {
            device.turnOff();
        } else {
            System.out.println("Device not found!");
        }
    }

    // Adjust the settings of a device
    public void adjustDevice(int id, int value) {

        SmartDevice device = findDevice(id);

        if (device == null) {
            System.out.println("Device not found!");
            return;
        }

        if (device instanceof Adjustable) {

            Adjustable adjustableDevice = (Adjustable) device;

            adjustableDevice.adjustSetting(value);

        } else {

            System.out.println(
                "This device does not have adjustable settings."
            );
        }
    }

    // Display the status of all devices
    public void displayAllDetails() {

        System.out.println("\n========== SMART HOME STATUS ==========");

        for (SmartDevice device : devices) {

            System.out.println();
            device.displayDetails();

        }

        System.out.println("\n=======================================");
    }
}