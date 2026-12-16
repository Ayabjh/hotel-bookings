package ac.uk.westminster.hotel.bookings.model;

public abstract class Room {
    private Long id;
    private int Number;
    private double nightlyRate;


    public Room (Long id, int Number, double nightlyRate) {
        this.id=id;
        this.Number=Number;
        this.nightlyRate=nightlyRate;
    }

    public Room (){}

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public int getNumber() {return Number;}
    public void setNumber(int number) {this.Number = number;}

    public double getNightlyRate() {return nightlyRate;}
    public void setNightlyRate(double nightlyRate) {this.nightlyRate = nightlyRate;}

    public abstract double calculateNightlyRate();// the classes must override it
}
