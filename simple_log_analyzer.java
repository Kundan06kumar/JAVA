public class LogAnalyzer {
    public static void main(String[] args) {
        String[] logs = {
            "INFO: Server Started",
            "ERROR: Database Failed",
            "INFO: User Login",
            "ERROR: Connection Timeout",
            "WARNING: Low Memory"
        };

        int errors = 0;
        int warnings = 0;
        int info = 0;

        for (String log : logs) {
            if (log.startsWith("ERROR")) {
                errors++;
            } else if (log.startsWith("WARNING")) {
                warnings++;
            } else if (log.startsWith("INFO")) {
                info++;
            }
        }

        System.out.println("Errors: " + errors);
        System.out.println("Warnings: " + warnings);
        System.out.println("Info Logs: " + info);
    }
}
