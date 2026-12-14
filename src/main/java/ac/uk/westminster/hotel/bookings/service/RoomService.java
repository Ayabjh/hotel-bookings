package ac.uk.westminster.hotel.bookings.service;


import ac.uk.westminster.hotel.bookings.model.Room;
import ac.uk.westminster.hotel.bookings.repository.RoomRepository;

public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }
    public List<Room> findAll() {
        return roomRepository.findAll();
    }


}
