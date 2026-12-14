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
}
