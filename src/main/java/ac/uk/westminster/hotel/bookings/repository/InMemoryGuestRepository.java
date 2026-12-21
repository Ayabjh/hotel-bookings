
package ac.uk.westminster.hotel.bookings.repository;

import  ac.uk.westminster.hotel.bookings.model.Guest;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryGuestRepository implements GuestRepository {

    private final Map<Long, Guest> guests = new HashMap<Long, Guest>();

    @Override
    public List<Guest> findAll() {
        return new ArrayList<Guest>(guests.values());
    }

    @Override
    public Optional<Guest> findById(Long id) {
        return Optional.ofNullable(guests.get(id));
    }

    @Override
    public Guest save(Guest guest) {
        guests.put(guest.getId(), guest);
        return guest;
    }

    @Override
    public void deleteById(Long id) {
        guests.remove(id);
    }
}
