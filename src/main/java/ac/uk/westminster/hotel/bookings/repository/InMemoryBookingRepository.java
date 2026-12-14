package ac.uk.westminster.hotel.bookings.repository;
import ac.uk.westminster.hotel.bookings.model.Booking;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.*;

public class InMemoryBookingRepository implements BookingRepository{

    private final Map<Long,Booking> bookings = new HashMap<>()
    @override
    public List<Booking> findAll() {
        return new ArrayList<>(bookings.values());
    }
    @Override
    public Optional<Booking> findById(Long id) {
        return Optional.ofNullable(rooms.get(id));
    }
    @Override
    public Room save(Room room){
        bookings.put(room.getId(), room);
        return room;
    }
    @Override
    public void deleteById(Long id) {
        bookings.remove(id);
    }

}
