public class CPUAlert {
    public static void main(String[] args) {
        double cpuUsage = 87.5;

        if (cpuUsage >= 90) {
            System.out.println("Critical CPU Usage!");
        } else if (cpuUsage >= 75) {
            System.out.println("Warning: High CPU Usage");
        } else {
            System.out.println("CPU Usage Normal");
        }
    }
}
