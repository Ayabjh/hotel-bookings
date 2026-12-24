package ac.uk.westminster.hotel.bookings.repository;
import ac.uk.westminster.hotel.bookings.model.Room;
import ac.uk.westminster.hotel.bookings.model.DoubleRoom;
import ac.uk.westminster.hotel.bookings.model.Suite;
import ac.uk.westminster.hotel.bookings.model.SingleRoom;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import java.util.*;
@Repository

public class InMemoryRoomRepository implements RoomRepository{

    private final Map<Long, Room> rooms = new HashMap<>();
    public InMemoryRoomRepository() {

        save(new SingleRoom(1L, 101, 250.0));
        save(new Suite(2L, 201, 400.0));
        save(new DoubleRoom(3L, 102, 700.0));
        save(new SingleRoom(4L, 105, 250.0));
        save(new DoubleRoom(5L, 202, 750.0));


    }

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

