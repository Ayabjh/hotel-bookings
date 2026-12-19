package ac.uk.westminster.hotel.bookings.service;

import ac.uk.westminster.hotel.bookings.repository.GuestRepository;

public class GuestService {

    private final GuestRepository guestrepository;

    public GuestService(GuestRepository guestrepository) {
        this.guestrepository = guestrepository;
    }
    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }
    public Guest getGuestById(Long id) {
        return guestRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Guest not found with ID: " + id));
    }
    Guest existingGuest = getGuestById(id);

        existingGuest.setName(updatedGuest.getName());
        existingGuest.setEmail(updatedGuest.getEmail());
        existingGuest.setPhoneNumber(updatedGuest.getPhoneNumber());

        return guestRepository.save(existingGuest);

    public void deleteGuest(Long id) {
        getGuestById(id);
        guestRepository.deleteById(id);
    }

}
