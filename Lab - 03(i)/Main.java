
import java.util.Scanner;

abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy) {
        sourceId = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource {

    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {

    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EnergySource e;

        System.out.println("Enter Solar Energy Details:");
        System.out.print("Source ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Source Name: ");
        String name1 = sc.nextLine();

        System.out.print("Energy Generated: ");
        double energy1 = sc.nextDouble();

        e = new SolarEnergy(id1, name1, energy1);

        System.out.println("\nSolar Energy Details:");
        e.display();

        System.out.println("\nEnter Wind Energy Details:");
        System.out.print("Source ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Source Name: ");
        String name2 = sc.nextLine();

        System.out.print("Energy Generated: ");
        double energy2 = sc.nextDouble();

        e = new WindEnergy(id2, name2, energy2);

        System.out.println("\nWind Energy Details:");
        e.display();

        sc.close();
    }
}

