package ac.uk.westminster.hotel.bookings.repository;

import ac.uk.westminster.hotel.bookings.model.Hotel;
import java.util.List;
import java.util.Optional;

public interface HotelRepository {

    List<Hotel> findAll();//Returns all hotel

    Optional<Hotel> findById(Long id);//Finds a hotel by its ID

    Hotel save (Hotel hotel);   //Saves a hotel

    void deleteById(Long id); //Deletes a hotel


}
