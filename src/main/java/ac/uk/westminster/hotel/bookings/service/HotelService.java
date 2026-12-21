
package ac.uk.westminster.hotel.bookings.service;

import ac.uk.westminster.hotel.bookings.model.Hotel;
import ac.uk.westminster.hotel.bookings.repository.HotelRepository;
import ac.uk.westminster.hotel.bookings.exception.NotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("hotel not found with ID: " + id));
    }

    public Hotel createHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public Hotel updatehotel(Long id, Hotel updatedHotel) {
        Hotel existingHotel = getHotelById(id);

        existingHotel.setName(updatedHotel.getName());
        existingHotel.setAddress(updatedHotel.getAddress());

        return hotelRepository.save(existingHotel);
    }

    public void deleteHotel(Long id) {
        getHotelById(id);
        hotelRepository.deleteById(id);
    }
}
