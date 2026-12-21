
package ac.uk.westminster.hotel.bookings.service;

import ac.uk.westminster.hotel.bookings.model.Room;
import ac.uk.westminster.hotel.bookings.repository.RoomRepository;
import ac.uk.westminster.hotel.bookings.exception.NotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Room not found with ID: " + id));
    }

    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    public Room updateRoom(Long id, Room updatedRoom) {
        Room existingRoom = getRoomById(id);

        existingRoom.setNumber(updatedRoom.getNumber());
        existingRoom.setNightlyRate(updatedRoom.getNightlyRate());

        return roomRepository.save(existingRoom);
    }

    public void deleteRoom(Long id) {
        getRoomById(id);
        roomRepository.deleteById(id);
    }

}
