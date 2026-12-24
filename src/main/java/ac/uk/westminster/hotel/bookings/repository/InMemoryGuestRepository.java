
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

    private final Map<Long, Guest> guests = new HashMap<>();

    public InMemoryGuestRepository() {

        save(new Guest(1L, "Ali Mado", "Ali@gmail.com", "07978978160", "London"));
        save(new Guest(2L, "Sara Chellaoui", "sarah@gmail.com", "07222769016", "Manchester"));
        save(new Guest(3L, "Anas Filali", "anas@gmail.com", "07659088933", "Birmingham"));
        save(new Guest(4L, "Rania Lakhdar", "Rania@gmail.com", "07438398100", "Oxford"));
        save(new Guest(5L, "Tom Taylor", "Tom@gmail.com", "07557090934", "Liverpool"));

    }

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
