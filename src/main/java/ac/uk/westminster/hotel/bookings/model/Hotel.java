package ac.uk.westminster.hotel.bookings.model;

public class Hotel {

    private Long id;
    private String name;
    private String address;

    public Hotel() {}


    public Hotel(Long hotelId, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public Long getHotelId() {return id;}
    public void setHotelId(Long hotelId) {this.id = hotelId;}

    public String getName() {return name;}
    public String getAddress() {return address;}
}
