
package ac.uk.westminster.hotel.bookings.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    void shouldCreateRoomNumber() {

        Room room = new SingleRoom(1L, 101, 250.0);

        assertNotNull(room);
        assertEquals(101, room.getNumber());
    }

    @Test
    void shouldCountRoomPrice() {

        Room room = new SingleRoom(1L, 101, 100.0);

        assertEquals(100.0, room.getNightlyRate());
    }
}
