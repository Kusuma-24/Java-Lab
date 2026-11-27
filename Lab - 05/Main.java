
import java.util.Scanner;

// Custom Exception
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean seats[] = new boolean[6];

    void reserveSeat(int seatNumber)
            throws SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > 5) {
            throw new IllegalArgumentException(
                "Invalid Seat Number!");
        }

        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException(
                "Seat Already Booked!");
        }

        seats[seatNumber] = true;

        System.out.println("Seat " + seatNumber +
                           " Reserved Successfully!");
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            String choice = "yes";

            while (choice.equalsIgnoreCase("yes")) {

                System.out.print("Enter Seat Number (1-5): ");
                int seat = sc.nextInt();

                r.reserveSeat(seat);

                System.out.print("Do you want to reserve another seat? (yes/no): ");
                choice = sc.next();
            }
        }

        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        catch (java.util.InputMismatchException e) {
            System.out.println("Incorrect Input! Enter a number.");
        }

        finally {
            System.out.println("Transaction Completed.");
            sc.close();
        }
    }
}
