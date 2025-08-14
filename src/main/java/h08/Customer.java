package h08;

import java.time.LocalDate;
import java.time.Period;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * Represents a customer.
 *
 * @param firstName   the first name of the customer
 * @param lastName    the last name of the customer
 * @param address     the address of the customer
 * @param dateOfBirth the date of birth of the customer
 */
public record Customer(
    String firstName,
    String lastName,
    String address,
    LocalDate dateOfBirth
) {
    /**
     * The minimum age of a customer.
     */
    private static final int MIN_AGE = 18;

    /**
     * Constructs a new customer.
     *
     * @param firstName   the first name of the customer
     * @param lastName    the last name of the customer
     * @param address     the address of the customer
     * @param dateOfBirth the date of birth of the customer
     */
    public Customer {
        assert firstName != null : "First name cannot be null";
        assert lastName != null : "Last name cannot be null";
        assert address != null : "Address cannot be null";
        assert dateOfBirth != null : "Date of birth cannot be null";
        assert age(dateOfBirth) >= MIN_AGE : "Custumer must be at least 18 years old";

    }
    private int age(LocalDate dateOfBirth){
        LocalDate currentDate = LocalDate.now();
        return Period.between(dateOfBirth, currentDate).getYears();
    }
}
