package ac.uk.westminster.hotel.bookings.service;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

@Component
public class DiscountPricing implements PricingRule{

    @Value("${hotel.discount.minimum-nights}")
    private long minimumNights;

    @Value("${hotel.discount.percentage}")
    private double discountPercentage;

    @Override
    public double apply(double price, long numberOfNights) {

        if (numberOfNights >= minimumNights) {
            return price * (1 - discountPercentage / 100);
        }

        return price;
    }
}
