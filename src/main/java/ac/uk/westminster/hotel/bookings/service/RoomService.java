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
    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Room not found with ID: " + id));
    }

    public Room updateRoom(Long id, Room updatedRoom) {
        Room existingRoom = getRoomById(id);

        existingRoom.setRoomNumber(updatedRoom.getRoomNumber());

        return roomRepository.save(existingRoom);
    }

    public void deleteRoom(Long id) {
        getRoomById(id);
        roomRepository.deleteById(id);
    }




}
