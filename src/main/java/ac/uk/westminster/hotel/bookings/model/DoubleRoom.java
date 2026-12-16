package ac.uk.westminster.hotel.bookings.model;

public class DoubleRoom extends Room {

    public DoubleRoom(Long id, int Number,double nightlyRate) {
        super(id, Number, nightlyRate);

    }

    @Override
    public double calculateNightlyRate() {
        return getNightlyRate();
    }
}
