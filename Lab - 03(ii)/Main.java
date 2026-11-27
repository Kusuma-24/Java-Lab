
import java.util.Scanner;

interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String number, String type, int hours) {
        vehicleNumber = number;
        vehicleType = type;
        parkingHours = hours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {

    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            return (2 * 20) + (parkingHours - 2) * 10;
        }
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs. " + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {

    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            return (2 * 50) + (parkingHours - 2) * 30;
        }
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs. " + calculateCharge());
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ParkingCharge p;

        System.out.println("Enter Two Wheeler Details:");
        System.out.print("Vehicle Number: ");
        String num1 = sc.nextLine();

        System.out.print("Parking Hours: ");
        int hours1 = sc.nextInt();
        sc.nextLine();

        p = new TwoWheeler(num1, hours1);

        System.out.println("\nTwo Wheeler Parking Details:");
        p.displayParkingDetails();

        System.out.println("\nEnter Four Wheeler Details:");
        System.out.print("Vehicle Number: ");
        String num2 = sc.nextLine();

        System.out.print("Parking Hours: ");
        int hours2 = sc.nextInt();

        p = new FourWheeler(num2, hours2);

        System.out.println("\nFour Wheeler Parking Details:");
        p.displayParkingDetails();

        sc.close();
    }
}
