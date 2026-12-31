
package ac.uk.westminster.hotel.bookings.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BookingTest {

    @Test
    void shouldCreateBooking() {

        Guest guest = new Guest(1L, "Aya", "aya@email.com",
                "07111111111", "London");

        Room room = new SingleRoom(1L, 101, 250.0);

        LocalDate checkIn = LocalDate.of(2027, 1, 10);
        LocalDate checkOut = LocalDate.of(2027, 1, 12);

        Booking booking = new Booking(1L, guest, room,
                checkIn, checkOut, 500.0);

        assertNotNull(booking);
        assertEquals(1L, booking.getId());
        assertEquals(guest, booking.getGuest());
        assertEquals(room, booking.getRoom());
    }

    @Test
    void shouldSetBookingDates() {

        Booking booking = new Booking();

        LocalDate checkIn = LocalDate.of(2027, 1, 10);
        LocalDate checkOut = LocalDate.of(2027, 1, 12);

        booking.setCheckInDate(checkIn);
        booking.setCheckOutDate(checkOut);

        assertEquals(checkIn, booking.getCheckInDate());
        assertEquals(checkOut, booking.getCheckOutDate());
    }

    @Test
    void shouldSetTotalPrice() {

        Booking booking = new Booking();

        booking.setTotalPrice(500.0);

        assertEquals(500.0, booking.getTotalPrice());
    }
}
