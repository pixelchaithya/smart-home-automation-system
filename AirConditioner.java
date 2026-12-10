public class AirConditioner extends SmartDevice implements Adjustable {

    private int temperature;

    public AirConditioner(int deviceId, String deviceName) {
        super(deviceId, deviceName);
        temperature = 24;
    }

    @Override
    public void adjustSetting(int value) {
        if (value >= 16 && value <= 30) {
            temperature = value;
            System.out.println("AC temperature set to " + temperature + "°C.");
        } else {
            System.out.println("Temperature must be between 16 and 30°C.");
        }
    }

    @Override
    public String getSettingDescription() {
        return "Temperature: " + temperature + "°C";
    }

    @Override
    public void displayDetails() {
        System.out.println("Air Conditioner: " + deviceName);
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
        System.out.println(getSettingDescription());
    }
}