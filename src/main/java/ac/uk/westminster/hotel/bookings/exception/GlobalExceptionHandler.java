package ac.uk.westminster.hotel.bookings.exception;


@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity <ErrorResponse> handleNotFound(NotFoundException ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .BODY(new ErrorResponse (ex.getMessage(),404));
    }




}
