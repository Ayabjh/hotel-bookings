package ac.uk.westminster.hotel.bookings.service;

public interface PricingRule {

    double apply(double price, long numberOfNights);

}
