package ac.uk.westminster.hotel.bookings.repository;
import ac.uk.westminster.hotel.bookings.model.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {
    List<Booking> findAll();//Returns all hotel

    Optional<Booking> findById(Long id);//Finds a hotel by its ID

    Booking save (Booking booking);   //Saves a hotel

    void deleteById(Long id);
}
