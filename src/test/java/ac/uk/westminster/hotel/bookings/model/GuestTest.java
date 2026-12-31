package ac.uk.westminster.hotel.bookings.model;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GuestTest {
    @Test
    void shouldCreateGuest() {
        Guest guest = new Guest(1L, "Amir", "Amir@email.com", "07889767866", "London");

        assertEquals(1L, guest.getId());
        assertEquals("Amir", guest.getName());
        assertEquals("Amir@email.com", guest.getEmail());
        assertEquals("07889767866", guest.getPhone());
        assertEquals("London", guest.getAddress());
    }
    @Test
    void shouldReturnGuestName() {
        Guest guest = new Guest();
        guest.setName("Amir");

        assertEquals("Amir", guest.getName());
    }

    @Test
    void shouldReturnGuestEmail() {
        Guest guest = new Guest();
        guest.setEmail("Amir@email.com");

        assertEquals("Amir@email.com", guest.getEmail());
    }


    @Test
    void shouldReturnGuestPhone() {
        Guest guest = new Guest();

        guest.setPhone("07889767866");

        assertEquals("07889767866", guest.getPhone());
    }

    @Test
    void shouldReturnGuestAddress() {
        Guest guest = new Guest();

        guest.setAddress("London");

        assertEquals("London", guest.getAddress());
    }
}



