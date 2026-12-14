package ac.uk.westminster.hotel.bookings.exception;
import

import java.time.LocalDate;
import java.time.LocalDateTime;.java.time.LocalDateTime;

public class ErrorResponse {
    private String message;
    private int status;
    private LocalDateTime timestamp;

    public ErrorResponse(String message,int status) {
        this.message = message;
        this.status = status;
        this.timestamp= LocalDateTime.now();

    }
    public String getMessage() {return message;}
    public int getStatus() {return status;}
    public LocalDateTime getTimestamp() {return timestamp;}
}
