package ac.uk.westminster.hotel.bookings.controller;


import ac.uk.westminster.hotel.bookings.service.BookingService;
import ac.uk.westminster.hotel.bookings.exception.NotFoundException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookingController.class)
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookingService bookingService;

    @Test
    void shouldReturn404WhenBookingDoesNotExist() throws Exception {

        when(bookingService.getBookingById(999L))
                .thenThrow(new NotFoundException("Booking not found with ID: 999"));

        // Act and Assert
        mockMvc.perform(get("/api/bookings/999"))
                .andExpect(status().isNotFound());
    }
    @Test
    void shouldReturnAllBookings() throws Exception {


        when(bookingService.getAllBookings())
                .thenReturn(List.of());

        mockMvc.perform(get("/api/bookings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

}