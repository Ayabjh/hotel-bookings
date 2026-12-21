package ac.uk.westminster.hotel.bookings.repository;
import ac.uk.westminster.hotel.bookings.model.Room;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import java.util.*;


@Repository

public class InMemoryRoomRepository implements RoomRepository{

    private final Map<Long, Room> rooms = new HashMap<>();

    @Override
    public List<Room> findAll() {
        return new ArrayList<>(rooms.values());
    }
    @Override
    public Optional<Room> findById(Long id) {
        return Optional.ofNullable(rooms.get(id));
    }
    @Override
    public Room save(Room room){
        rooms.put(room.getId(), room);
        return room;
    }
    @Override
    public void deleteById(Long id) {
        rooms.remove(id);
    }
}

