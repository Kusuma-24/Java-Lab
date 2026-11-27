import java.util.Scanner;

class Student {
    String usn;
    String name;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        sc.close();
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println("Enter Student 1 Details:");
        s1.accept();

        System.out.println("\nEnter Student 2 Details:");
        s2.accept();

        System.out.println("\nStudent Details:");

        s1.display();
        s2.display();

    }
}

