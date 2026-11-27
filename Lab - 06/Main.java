
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email Address: ");
        String email = sc.nextLine();

        // 1. Length
        System.out.println("Length: " + email.length());

        // 2. Extract Username
        int at = email.indexOf('@');
        String username = email.substring(0, at);
        System.out.println("Username: " + username);

        // 3. Extract Domain
        String domain = email.substring(at + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in")) {
            System.out.println("Belongs to BMSCE");
        } else {
            System.out.println("Does not belong to BMSCE");
        }

        // 4. Convert to lowercase
        System.out.println("Lowercase: " + email.toLowerCase());

        // 5. Check prefix
        System.out.print("Enter Prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix)) {
            System.out.println("Email starts with given prefix");
        } else {
            System.out.println("Email does not start with given prefix");
        }

        // 6. Check suffix
        if (email.endsWith("bmsce.ac.in")) {
            System.out.println("Email ends with valid domain");
        } else {
            System.out.println("Email does not end with valid domain");
        }

        // 7. Replace domain
        String updated = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in"
        );
        System.out.println("Updated Email: " + updated);

        // 8. Check sequence
        System.out.print("Enter sequence to search: ");
        String seq = sc.nextLine();

        if (email.contains(seq)) {
            System.out.println("Sequence found");
        } else {
            System.out.println("Sequence not found");
        }

        // 9. Remove leading and trailing spaces
        String trimmed = email.trim();
        System.out.println("Trimmed Email: " + trimmed);

        // 10. Compare two emails ignoring case
        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if (trimmed.equalsIgnoreCase(email2.trim())) {
            System.out.println("Both emails are identical");
        } else {
            System.out.println("Emails are different");
        }

        sc.close();
    }
}

