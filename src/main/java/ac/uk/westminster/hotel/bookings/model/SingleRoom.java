package ac.uk.westminster.hotel.bookings.model;

public class SingleRoom extends Room {


    public SingleRoom(Long id, int Number,double nightlyRate) {
        super(id, Number, nightlyRate);

    }

    @Override
    public double calculateNightlyRate() {
        return getNightlyRate();
    }
}
