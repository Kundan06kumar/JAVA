import java.util.HashMap;
import java.util.Map;

public class VotingSystem {
    public static void main(String[] args) {
        String[] votes = {
            "A", "B", "A", "C", "A", "B"
        };

        HashMap<String, Integer> results = new HashMap<>();

        for (String vote : votes) {
            results.put(vote,
                    results.getOrDefault(vote, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : results.entrySet()) {
            System.out.println(entry.getKey() +
                    " received " + entry.getValue() + " votes");
        }
    }
}
