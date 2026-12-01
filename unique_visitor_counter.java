import java.util.HashSet;

public class VisitorCounter {
    public static void main(String[] args) {
        String[] visitors = {
            "user101", "user102", "user101",
            "user103", "user102", "user104"
        };

        HashSet<String> uniqueVisitors = new HashSet<>();

        for (String visitor : visitors) {
            uniqueVisitors.add(visitor);
        }

        System.out.println("Unique Visitors: " +
                uniqueVisitors.size());
    }
}
