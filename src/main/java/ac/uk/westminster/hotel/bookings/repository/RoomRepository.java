package ac.uk.westminster.hotel.bookings.repository;
import ac.uk.westminster.hotel.bookings.model.Room;
import java.util.List;
import java.util.Optional;

public interface  RoomRepository {
    List<Room> findAll();

    Optional<Room> findById(Long id);

    Room save(Room room);

    void deleteById(Long id);
}

