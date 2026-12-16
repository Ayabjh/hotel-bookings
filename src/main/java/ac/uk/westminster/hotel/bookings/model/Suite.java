package ac.uk.westminster.hotel.bookings.model;

public class Suite extends Room  {


    public Suite(Long id, int Number,double nightlyRate) {
        super(id, Number, nightlyRate);

    }

    @Override
    public double calculateNightlyRate() {
        return getNightlyRate();
    }
}
