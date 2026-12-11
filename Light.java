
public class Light extends SmartDevice {

    private int brightness;

    public Light(int id, String name) {
        super(id, name);
        brightness = 50;
    }

    public void setBrightness(int brightness) {
        if (brightness < 0 || brightness > 100) {
            System.out.println("Brightness must be between 0 and 100.");
            return;
        }

        this.brightness = brightness;
        System.out.println("Light brightness set to " + brightness + "%.");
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
    public void displayStatus() {
        System.out.println(getDeviceName() + " | " +
                (isOn() ? "ON" : "OFF") +
                " | Brightness: " + brightness + "%");
    }
}
