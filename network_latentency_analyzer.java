public class LatencyAnalyzer {
    public static void main(String[] args) {
        int[] latency = {25, 40, 35, 120, 30};
        int total = 0;

        for (int value : latency) {
            total += value;

            if (value > 100) {
                System.out.println("High Latency: " + value + " ms");
            }
        }

        double average = (double) total / latency.length;

        System.out.println("Average Latency: " + average + " ms");
    }
}
