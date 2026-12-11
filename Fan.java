
public class Fan extends SmartDevice implements Adjustable {

    private int speed;

    public Fan(int deviceId, String deviceName) {
        super(deviceId, deviceName);
        speed = 1;
    }

    @Override
    public void adjustSetting(int value) {
        if (value >= 1 && value <= 5) {
            speed = value;
            System.out.println("Fan speed set to " + speed + ".");
        } else {
            System.out.println("Fan speed must be between 1 and 5.");
        }
    }

    @Override
    public String getSettingDescription() {
        return "Fan Speed: " + speed;
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Fan is rotating.");
    }

    @Override
    public void turnOff() {
        super.turnOff();
        System.out.println("Fan has stopped rotating.");
    }

    @Override
    public void displayDetails() {
        System.out.println("Device ID: " + deviceId);
        System.out.println("Device Name: " + deviceName);
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
        System.out.println(getSettingDescription());
    }
}

