package ac.uk.westminster.hotel.bookings.service;

import ac.uk.westminster.hotel.bookings.model.Booking;
import ac.uk.westminster.hotel.bookings.repository.BookingRepository;

public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
