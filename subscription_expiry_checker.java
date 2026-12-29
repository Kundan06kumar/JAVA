import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class SubscriptionChecker {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate expiry = LocalDate.of(2027, 1, 30);

        long days = ChronoUnit.DAYS.between(today, expiry);

        if (days < 0) {
            System.out.println("Subscription Expired");
        } else {
            System.out.println("Subscription Active");
            System.out.println("Days Remaining: " + days);
        }
    }
}
