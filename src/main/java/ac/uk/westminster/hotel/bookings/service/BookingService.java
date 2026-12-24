package ac.uk.westminster.hotel.bookings.service;
import ac.uk.westminster.hotel.bookings.model.Booking;
import ac.uk.westminster.hotel.bookings.repository.BookingRepository;
import ac.uk.westminster.hotel.bookings.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Booking not found with ID: " + id));
    }

    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }
    public Booking updateBooking(Long id, Booking updatedBooking) {
        Booking existingBooking = getBookingById(id);

        existingBooking.setGuest(updatedBooking.getGuest());
        existingBooking.setRoom(updatedBooking.getRoom());
        existingBooking.setCheckInDate(updatedBooking.getCheckInDate());
        existingBooking.setCheckOutDate(updatedBooking.getCheckOutDate());
        existingBooking.setTotalPrice(updatedBooking.getTotalPrice());

        return bookingRepository.save(existingBooking);
    }
    public void deleteBooking(Long id) {
        getBookingById(id);
        bookingRepository.deleteById(id);
    }

}
