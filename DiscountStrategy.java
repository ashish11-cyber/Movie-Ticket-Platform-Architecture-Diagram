public interface DiscountStrategy {
    double calculateDiscount(double originalPrice, int ticketCount, LocalTime showTime);
}

// Strategy for 50% off on the 3rd ticket
public class BulkBookingStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(double originalPrice, int ticketCount, LocalTime showTime) {
        if (ticketCount >= 3) {
            return originalPrice * 0.50; // Discount applies to the 3rd ticket
        }
        return 0;
    }
}

// Strategy for Afternoon shows (e.g., 12 PM to 4 PM)
public class AfternoonShowStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(double originalPrice, int ticketCount, LocalTime showTime) {
        if (showTime.isAfter(LocalTime.of(12, 0)) && showTime.isBefore(LocalTime.of(16, 0))) {
            return originalPrice * 0.20;
        }
        return 0;
    }
}