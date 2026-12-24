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

    public InMemoryHotelRepository() {

        save(new Hotel(1L, "The Lantern House", "London"));
        save(new Hotel(2L, "Geneva Marriot Hoytel", "Manchester"));
        save(new Hotel(3L, "La Mamounia", "Birmingham"));
        save(new Hotel(4L, "The classic Regency", "Oxford"));
        save(new Hotel(5L, "The imperial Retreat", "Liverpool"));
        save(new Hotel(4L, "Grandiose Heaven", "Oxford"));
        save(new Hotel(5L, "Seaside Hotel", "Liverpool"));

    }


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

