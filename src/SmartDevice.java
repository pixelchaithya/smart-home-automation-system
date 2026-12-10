
public abstract class SmartDevice implements Switchable {

    protected int deviceId;
    protected String deviceName;
    protected boolean isOn;

    public SmartDevice(int deviceId, String deviceName) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.isOn = false;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public boolean getStatus() {
        return isOn;
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(deviceName + " is now ON.");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println(deviceName + " is now OFF.");
    }

    public abstract void displayDetails();
}
