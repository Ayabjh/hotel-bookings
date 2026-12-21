package ac.uk.westminster.hotel.bookings.repository;
import ac.uk.westminster.hotel.bookings.model.Booking;
import org.springframework.stereotype.Repository;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;

@Repository

public class InMemoryBookingRepository implements BookingRepository{

    private final Map<Long,Booking> bookings = new HashMap<>();
    @Override
    public List<Booking> findAll() {
        return new ArrayList<>(bookings.values());
    }
    @Override
    public Optional<Booking> findById(Long id) {
        return Optional.ofNullable(bookings.get(id));
    }
    @Override
    public Booking save(Booking booking){
        bookings.put(booking.getId(), booking);
        return booking;
    }
    @Override
    public void deleteById(Long id) {
        bookings.remove(id);
    }

}
