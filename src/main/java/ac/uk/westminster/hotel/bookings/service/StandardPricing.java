package ac.uk.westminster.hotel.bookings.service;


public class StandardPricing implements PricingRule{
    @Override
    public double apply(double price, long numberOfNights) {

        return price;
    }
}