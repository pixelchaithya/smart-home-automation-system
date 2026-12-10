public class SecuritySystem extends SmartDevice {

    public SecuritySystem(int deviceId, String deviceName) {
        super(deviceId, deviceName);
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("Security monitoring ACTIVATED.");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println("Security monitoring DEACTIVATED.");
    }

    @Override
    public void displayDetails() {
        System.out.println("Security System: " + deviceName);
        System.out.println("Status: " +
                (isOn ? "MONITORING ACTIVE" : "MONITORING INACTIVE"));
    }
}