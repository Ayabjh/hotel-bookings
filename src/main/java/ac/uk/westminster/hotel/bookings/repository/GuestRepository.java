package ac.uk.westminster.hotel.bookings.repository;
import ac.uk.westminster.hotel.bookings.model.Guest;
import java.util.List;
import java.util.Optional;

public interface  GuestRepository {

    List<Guest> findAll();//Returns all guests


    Optional<Guest> findById(Long id);//Finds a guest by its ID

    Guest save (Guest guest);   //Saves a guest

    void deleteById(Long id);
}
