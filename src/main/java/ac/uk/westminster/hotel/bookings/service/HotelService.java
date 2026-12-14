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



}
