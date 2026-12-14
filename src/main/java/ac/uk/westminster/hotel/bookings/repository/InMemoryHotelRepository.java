package ac.uk.westminster.hotel.bookings.repository;
import java.util.*;

public class InMemoryHotelRepository implements GuestRepository {

    public final Map <Long,Hotel>hotels = new HashMap<>();


    @Override
    public List<Hotel> findAll() {
        return new ArrayList<>(hotels.values());
    }
    @Override
    public Optional<Hotel> findById(Long id) {
        return Optional.ofNullable(hotels.get(id));
    }
    @Override
    public Hotel save(Hotel hotel){
        hotels.put(hotel.getId(), hotel);
        return hotel;
    }
    @Override
    public void deleteById(Long id) {
        hotels.remove(id);
    }
}
}
