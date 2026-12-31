public class MemoryMonitor {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();

        long total = runtime.totalMemory();
        long free = runtime.freeMemory();
        long used = total - free;

        System.out.println("Total: " + total / 1048576.0 + " MiB");
        System.out.println("Used: " + used / 1048576.0 + " MiB");
        System.out.println("Free: " + free / 1048576.0 + " MiB");
    }
}
