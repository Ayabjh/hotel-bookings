package ac.uk.westminster.hotel.bookings.repository;

import ac.uk.westminster.hotel.bookings.model.Room;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryGuestRepository implements GuestRepository{

    @override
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
