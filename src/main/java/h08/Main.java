package h08;

import org.tudalgo.algoutils.student.test.StudentTestUtils;

import java.time.LocalDate;

/**
 * Main entry point in executing the program.
 */
public class Main {

    /**
     * Epsilon for comparing double values.
     */
    private static final double EPSILON = 0.0001;

    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        Customer customer1 = new Customer("Minh Truong", "Nguyen", "Vojanova 305/38, 46010, Liberec", LocalDate.of(2002,7,27));
        Customer customer2 = new Customer("Tomáš", "Kuna", "Noackstraße 32, Darmstadt", LocalDate.of(2003, 2, 12));

        Bank bank1 = new Bank("N26", 42);
        Bank bank2 = new Bank("Sparkasse", 123);

        bank1.add(customer1);
        bank2.add(customer2);
        bank1.add(bank2);

        Account account1 = bank1.getAccounts()[0];
        Account account2 = bank2.getAccounts()[0];

        bank1.deposit(account1.getIban(), 20000);
        bank2.deposit(account2.getIban(), 20000);

        Status status = bank1.transfer(account1.getIban(), account2.getIban(), bank2.getBic(), 1000, "transfer");

        StudentTestUtils.testWithinRange(21000 - EPSILON, 21000 + EPSILON, account1.getBalance());
        StudentTestUtils.testWithinRange(19000 - EPSILON,19000 + EPSILON, account2.getBalance());
        StudentTestUtils.testEquals("Success", status.toString());

        Status errorStatus = bank1.transfer(account1.getIban(), account2.getIban(), 999, 500, "testing");
        StudentTestUtils.testEquals("Canceled", errorStatus.toString());

        StudentTestUtils.testThrows(IllegalArgumentException.class, () -> bank1.withdraw(account1.getIban(), 25000));
        StudentTestUtils.printTestResults();
    }
}
