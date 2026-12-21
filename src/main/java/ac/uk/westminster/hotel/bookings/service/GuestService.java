package ac.uk.westminster.hotel.bookings.service;
import ac.uk.westminster.hotel.bookings.model.Guest;
import ac.uk.westminster.hotel.bookings.repository.GuestRepository;
import ac.uk.westminster.hotel.bookings.exception.NotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GuestService {

    private final GuestRepository guestRepository;

    public GuestService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }
    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }
    public Guest getGuestById(Long id) {
        return guestRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Guest not found with ID: " + id));
    }
    public Guest createGuest(Guest guest) {
        return guestRepository.save(guest);
    }
    public Guest updateGuest(Long id, Guest updatedGuest) {
        Guest existingGuest = getGuestById(id);

        existingGuest.setName(updatedGuest.getName());
        existingGuest.setEmail(updatedGuest.getEmail());
        existingGuest.setPhone(updatedGuest.getPhone());
        existingGuest.setAddress(updatedGuest.getAddress());

        return guestRepository.save(existingGuest);
    }
    public void deleteGuest(Long id) {
        getGuestById(id);
        guestRepository.deleteById(id);
    }

}
