package ac.uk.westminster.hotel.bookings.model;
import java.time.LocalDate;

public class Booking {
    private Long id;
    private Guest guest;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalPrice;

    public Booking(){}

    public Booking (Long id, Guest guest, Room room,
                    LocalDate checkInDate, LocalDate checkOutDate,
                    double totalPrice){
        this.id = id;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
    }

    public Long getId() {return id;}
    public void setId(Long id) { this.id = id;}

    public Guest getGuest() {return guest;}
    public void setGuest(Guest guest) {this.guest = guest;}

    public Room getRoom() {return room;}
    public void setRoom(Room room) {this.room = room;}

    public LocalDate getCheckInDate() {return checkInDate;}
    public void setCheckInDate(LocalDate checkInDate){
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {return checkOutDate;}
    public void  setCheckOutDate(LocalDate checkOutDate){
        this.checkOutDate=checkOutDate;
    }
    //stores the final price
    public double getTotalPrice() {return totalPrice;}
    public void setTotalPrice(double totalPrice) {this.totalPrice = totalPrice;}





}
