
public class Light extends SmartDevice implements Adjustable {

    private int brightness;

    public Light(int deviceId, String deviceName) {
        super(deviceId, deviceName);
        brightness = 50;
    }

    @Override
    public void adjustSetting(int value) {
        if (value >= 0 && value <= 100) {
            brightness = value;
            System.out.println("Light brightness set to "
                    + brightness + "%.");
        } else {
            System.out.println("Brightness must be between 0 and 100.");
        }
    }

    @Override
    public String getSettingDescription() {
        return "Brightness: " + brightness + "%";
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Light is illuminating the room.");
    }

    @Override
    public void turnOff() {
        super.turnOff();
        System.out.println("Light has been switched off.");
    }

    @Override
    public void displayDetails() {
        System.out.println("Device ID: " + deviceId);
        System.out.println("Device Name: " + deviceName);
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
        System.out.println(getSettingDescription());
    }
}
