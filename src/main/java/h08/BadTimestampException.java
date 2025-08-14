package h08;

import java.time.LocalDate;

public class BadTimestampException extends RuntimeException {
    public BadTimestampException (LocalDate timestamp){
        super("Bad timestamp: " + timestamp);
    }
}
