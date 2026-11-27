
import transaction.Account;
import reports.TransactionReport;

public class Main {
    public static void main(String[] args) {

        Account a = new Account(1001, 5000);

        System.out.println("Initial Balance: " + a.getBalance());

        a.deposit(2000);

        a.withdraw(1000);

        TransactionReport r = new TransactionReport();

        r.generateReport(a);

        a.deposit(1000);

        a.withdraw(5000);

        r.generateReport(a);
    }
}
