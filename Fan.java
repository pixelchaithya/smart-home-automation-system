
public class Fan extends SmartDevice {

    private int speed;

    public Fan(int id, String name) {
        super(id, name);
        speed = 1;
    }

    public void setSpeed(int speed) {
        if (speed < 1 || speed > 5) {
            System.out.println("Fan speed must be between 1 and 5.");
            return;
        }

        this.speed = speed;
        System.out.println("Fan speed set to " + speed + ".");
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
    public void displayStatus() {
        System.out.println(getDeviceName() + " | " +
                (isOn() ? "ON" : "OFF") +
                " | Speed: " + speed);
    }
}
