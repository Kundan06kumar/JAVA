public class SystemInformation {
    public static void main(String[] args) {
        System.out.println("Operating System: " +
                System.getProperty("os.name"));

        System.out.println("OS Version: " +
                System.getProperty("os.version"));

        System.out.println("Java Version: " +
                System.getProperty("java.version"));

        System.out.println("Architecture: " +
                System.getProperty("os.arch"));

        System.out.println("Available Processors: " +
                Runtime.getRuntime().availableProcessors());
    }
}
