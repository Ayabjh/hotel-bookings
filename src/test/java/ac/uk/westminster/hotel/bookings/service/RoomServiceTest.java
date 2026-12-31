package ac.uk.westminster.hotel.bookings.service;
import ac.uk.westminster.hotel.bookings.model.Room;
import ac.uk.westminster.hotel.bookings.model.SingleRoom;
import ac.uk.westminster.hotel.bookings.repository.RoomRepository;
import ac.uk.westminster.hotel.bookings.model.DoubleRoom;
import ac.uk.westminster.hotel.bookings.model.Suite;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class  RoomServiceTest {
    @Mock
    private RoomRepository roomRepository;

    @InjectMocks
    private RoomService roomService;

    @Test
    void shouldUpdateRoomSuccessfully() {

        Room existingRoom = new SingleRoom(1L, 101, 250.0);

        Room updatedRoom = new SingleRoom(1L, 202, 350.0);

        when(roomRepository.findById(1L))
                .thenReturn(Optional.of(existingRoom));
        when(roomRepository.save(existingRoom))
                .thenReturn(existingRoom);

        Room result = roomService.updateRoom(1L, updatedRoom);
        assertEquals(202, result.getNumber());
        assertEquals(350.0, result.getNightlyRate(), 0.001);
        verify(roomRepository).findById(1L);
        verify(roomRepository).save(existingRoom);
    }
    @Test
    void shouldReturnOnlySuiteRoomsWhenSearchingByType() {

        Room singleRoom = new SingleRoom(1L, 101, 250.0);
        Room doubleRoom = new DoubleRoom(2L, 201, 400.0);
        Room suite = new Suite(3L, 205, 500.0);

        when(roomRepository.findAll())
                .thenReturn(List.of(singleRoom, doubleRoom, suite));

        List<Room> result = roomService.searchRoomsByType("SUITE");
        assertEquals(1, result.size());
        assertSame(suite, result.get(0));

        verify(roomRepository).findAll();
    }
    @Test
    void shouldCreateRoomSuccessfully() {
        Room room = new DoubleRoom(4L, 305, 400.0);

        when(roomRepository.save(room))
                .thenReturn(room);
        Room result = roomService.createRoom(room);

        assertSame(room, result);
        assertEquals(305, result.getNumber());
        assertEquals(400.0, result.getNightlyRate(), 0.001);

        verify(roomRepository).save(room);
    }

}

