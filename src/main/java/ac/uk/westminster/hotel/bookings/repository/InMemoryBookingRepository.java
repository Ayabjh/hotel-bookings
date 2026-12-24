package ac.uk.westminster.hotel.bookings.repository;
import ac.uk.westminster.hotel.bookings.model.Booking;
import org.springframework.stereotype.Repository;
import ac.uk.westminster.hotel.bookings.model.Room;
import ac.uk.westminster.hotel.bookings.model.Guest;
import ac.uk.westminster.hotel.bookings.model.SingleRoom;
import ac.uk.westminster.hotel.bookings.model.DoubleRoom;
import ac.uk.westminster.hotel.bookings.model.Suite;

import java.time.LocalDate;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;

@Repository

public class InMemoryBookingRepository implements BookingRepository{

    private final Map<Long,Booking> bookings = new HashMap<>();

    public InMemoryBookingRepository() {

        LocalDate checkIn = LocalDate.now().plusDays(10);
        LocalDate checkOut = checkIn.plusDays(2);

        Guest guest1 = new Guest(1L, "Ali Mado", "Ali@gmail.com", "07978978160", "London");
        Guest guest2 = new Guest(2L, "Sara Chellaoui", "sarah@gmail.com", "07222769016", "Manchester");
        Guest guest3 = new Guest(3L, "Anas Filali", "anas@gmail.com", "07659088933", "Birmingham");
        Guest guest4 = new Guest(4L, "Rania Lakhdar", "Rania@gmail.com", "07438398100", "Oxford");
        Guest guest5 = new Guest(5L, "Tom Taylor", "Tom@gmail.com", "07557090934", "Liverpool");

        Room room1 = new SingleRoom(1L, 101, 250.0);
        Room room3 = new Suite(2L, 201, 400.0);
        Room room2 = new DoubleRoom(3L, 102, 700.0);
        Room room4 = new SingleRoom(4L, 105, 250.0);
        Room room5 = new DoubleRoom(5L, 202, 750.0);

        save(new Booking(1L, guest1, room1, checkIn, checkOut, 500.0));
        save(new Booking(2L, guest2, room2, checkIn, checkOut, 800.0));
        save(new Booking(3L, guest3, room3, checkIn, checkOut, 1400.0));
        save(new Booking(4L, guest4, room4, checkIn, checkOut, 500.0));
        save(new Booking(5L, guest5, room5, checkIn, checkOut, 1500.0));
    }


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
