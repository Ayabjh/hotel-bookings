package ac.uk.westminster.hotel.bookings.service;


import ac.uk.westminster.hotel.bookings.repository.HotelRepository;

@Service
public class HotelService {

    private final HotelRepository hotelrepository;

    public HotelService(HotelRepository hotelrepository) {
        this.hotelrepository = hotelrepository;
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException(id));
    }
    public Hotel createHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }
    public void deleteHotel(Long id) {
        getHotelById(id);
        hotelRepository.deleteById(id);
    }



}
