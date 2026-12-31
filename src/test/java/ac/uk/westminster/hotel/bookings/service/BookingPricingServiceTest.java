package ac.uk.westminster.hotel.bookings.service;
import ac.uk.westminster.hotel.bookings.model.*;
import ac.uk.westminster.hotel.bookings.repository.BookingRepository;
import ac.uk.westminster.hotel.bookings.repository.GuestRepository;
import ac.uk.westminster.hotel.bookings.repository.RoomRepository;
import ac.uk.westminster.hotel.bookings.model.CancellationRecord;
import ac.uk.westminster.hotel.bookings.exception.NotFoundException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import java.util.Map;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookingPricingServiceTest {
    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private GuestRepository guestRepository;

    @Mock
    private RoomRepository roomRepository;

    @Spy
    private DiscountPricing pricingRule = new DiscountPricing();

    @InjectMocks
    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(pricingRule, "minimumNights", 5L);
        ReflectionTestUtils.setField(pricingRule, "discountPercentage", 10.0);
    }

    @Test
    void shouldApplyTenPercentDiscountForFiveNights() {


        Guest guest = new Guest(
                2L, "Sophie", "sophie@email.com", "07987654321", "Manchester");
        Room room = new Suite(2L, 205, 500.0);

        when(guestRepository.findById(1L))
                .thenReturn(Optional.of(guest));

        when(roomRepository.findById(1L))
                .thenReturn(Optional.of(room));

        when(bookingRepository.findByRoomId(1L))
                .thenReturn(List.of());

        when(bookingRepository.save(any(Booking.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));


        Booking result = bookingService.createBooking(
                1L,
                1L,
                LocalDate.of(2027, 3, 18),
                LocalDate.of(2027, 3, 23)
        );


        assertEquals(2250.0, result.getTotalPrice(), 0.001);
        assertEquals(2500.0, result.getOriginalPrice(), 0.001);
        assertEquals(10.0, result.getDiscountPercentage(), 0.001);

        verify(bookingRepository).save(any(Booking.class));
    }
    @Test
    void shouldNotApplyDiscountForFewerThanFiveNights() {


        Guest guest = new Guest(
                3L, "Daniel", "daniel@email.com", "07765432109", "Birmingham");
        Room room = new SingleRoom(2L, 207, 250.0);

        when(guestRepository.findById(2L))
                .thenReturn(Optional.of(guest));

        when(roomRepository.findById(2L))
                .thenReturn(Optional.of(room));

        when(bookingRepository.findByRoomId(2L))
                .thenReturn(List.of());

        when(bookingRepository.save(any(Booking.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));


        Booking result = bookingService.createBooking(
                2L,
                2L,
                LocalDate.of(2027, 1, 18),
                LocalDate.of(2027, 1, 21)
        );


        assertEquals(750.0, result.getTotalPrice(), 0.001);
        assertEquals(750.0, result.getOriginalPrice(), 0.001);
        assertEquals(0.0, result.getDiscountPercentage(), 0.001);

        verify(bookingRepository).save(any(Booking.class));
    }
    @Test
    void shouldCancelBookingSuccessfully() {

        Long bookingId = 1L;
        Booking booking = new Booking();

        when(bookingRepository.findById(bookingId))
                .thenReturn(Optional.of(booking));


        CancellationRecord result =
                bookingService.cancelBooking(
                        bookingId, "Change of illness");


        assertEquals(bookingId, result.getBookingId());
        assertEquals("Change of illness", result.getReason());
        assertNotNull(result.getCancelledAt());
        assertSame(result, booking.getCancellationRecord());

        verify(bookingRepository).save(booking);
    }
    @Test
    void shouldCalculateBookingSummaryCorrectly() {


        Booking booking1 = new Booking();
        booking1.setTotalPrice(500.0);

        Booking booking2 = new Booking();
        booking2.setTotalPrice(700.0);

        Booking booking3 = new Booking();
        booking3.setTotalPrice(300.0);

        when(bookingRepository.findAll())
                .thenReturn(List.of(booking1, booking2, booking3));


        Map<String, Object> result = bookingService.getBookingSummary();


        assertEquals(3L, result.get("totalBookings"));
        assertEquals(1500.0, (Double) result.get("totalRevenue"), 0.001);

        verify(bookingRepository).findAll();
    }
    @Test
    void shouldThrowNotFoundExceptionWhenGuestDoesNotExist() {


        LocalDate checkInDate = LocalDate.of(2027, 4, 10);
        LocalDate checkOutDate = LocalDate.of(2027, 4, 12);

        when(guestRepository.findById(99L))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(NotFoundException.class, () ->
                bookingService.createBooking(
                        99L,
                        1L,
                        checkInDate,
                        checkOutDate
                ));

        verify(roomRepository, never()).findById(anyLong());
        verify(bookingRepository, never()).save(any(Booking.class));
    }

}




