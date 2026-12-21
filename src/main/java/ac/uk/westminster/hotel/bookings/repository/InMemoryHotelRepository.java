package ac.uk.westminster.hotel.bookings.repository;
import ac.uk.westminster.hotel.bookings.model.Hotel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryHotelRepository implements HotelRepository {

    private final Map <Long,Hotel>hotels = new HashMap<>();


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

