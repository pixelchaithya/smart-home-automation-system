
import java.util.Scanner;

public class Main {

    // Reads an integer safely from the user
    public static int readNumber(Scanner sc) {

        while (!sc.hasNextInt()) {

            System.out.print("Please enter a valid number: ");
            sc.next();

        }

        return sc.nextInt();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create the Smart Home Manager
        SmartHomeManager home = new SmartHomeManager();

        int choice;

        System.out.println("\n====================================");
        System.out.println("       SMART HOME AUTOMATION");
        System.out.println("====================================");
        System.out.println("Welcome to your Smart Home!");

        do {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. View All Devices");
            System.out.println("2. Turn ON a Device");
            System.out.println("3. Turn OFF a Device");
            System.out.println("4. Adjust Device Settings");
            System.out.println("5. View Device Status");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            choice = readNumber(sc);

            switch (choice) {

                case 1:

                    home.displayDevices();
                    break;

                case 2:

                    home.displayDevices();

                    System.out.print("\nEnter Device ID to turn ON: ");

                    int onId = readNumber(sc);

                    home.turnDeviceOn(onId);
                    break;

                case 3:

                    home.displayDevices();

                    System.out.print("\nEnter Device ID to turn OFF: ");

                    int offId = readNumber(sc);

                    home.turnDeviceOff(offId);
                    break;

                case 4:

                    home.displayDevices();

                    System.out.print("\nEnter Device ID to adjust: ");

                    int adjustId = readNumber(sc);

                    System.out.println("\nAvailable settings:");
                    System.out.println("Light - Brightness (0 to 100)");
                    System.out.println("Fan - Speed (1 to 5)");
                    System.out.println("AC - Temperature (16 to 30)");

                    System.out.print("\nEnter new setting value: ");

                    int value = readNumber(sc);

                    home.adjustDevice(adjustId, value);
                    break;

                case 5:

                    home.displayAllDetails();
                    break;

                case 6:

                    System.out.println(
                        "\nThank you for using Smart Home Automation!"
                    );

                    System.out.println("Exiting application...");
                    break;

                default:

                    System.out.println(
                        "Invalid choice! Please select between 1 and 6."
                    );
            }

        } while (choice != 6);

        sc.close();
    }
}