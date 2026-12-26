import java.util.Arrays;
import java.util.List;

public class ProductFilter {
    public static void main(String[] args) {
        List<Integer> prices =
                Arrays.asList(500, 1200, 800, 2500, 300);

        System.out.println("Products Under Rs. 1000:");

        prices.stream()
              .filter(price -> price < 1000)
              .sorted()
              .forEach(System.out::println);
    }
}
