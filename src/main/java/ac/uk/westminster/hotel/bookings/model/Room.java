package ac.uk.westminster.hotel.bookings.model;

public abstract class Room {
    private Long id;
    private int number;
    private double nightlyRate;


    public Room (Long id, int number, double nightlyRate) {
        this.id=id;
        this.number=number;
        this.nightlyRate=nightlyRate;
    }

    public Room (){}

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public int getNumber() {return number;}
    public void setNumber(int number) {this.number = number;}

    public double getNightlyRate() {return nightlyRate;}
    public void setNightlyRate(double nightlyRate) {this.nightlyRate = nightlyRate;}

    public abstract double calculateNightlyRate();// the classes must override it
}
