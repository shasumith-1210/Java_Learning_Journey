// Topic - 6 : Application Log Analyzer

/*
 * APPLICATION LOG ANALYZER
 *
 * This program examines sample log lines and counts their severity levels.
 */

public class ApplicationLogAnalyzer {
    public static void main(String[] args) {
        String[] logs = {
            "INFO: Application started",
            "ERROR: Database connection failed",
            "WARNING: High memory usage",
            "INFO: User logged in",
            "ERROR: Request timed out"
        };

        int infoCount = 0;
        int warningCount = 0;
        int errorCount = 0;

        // Identifying Log Levels
        for (String log : logs) {
            if (log.startsWith("INFO:")) {
                infoCount++;
            } else if (log.startsWith("WARNING:")) {
                warningCount++;
            } else if (log.startsWith("ERROR:")) {
                errorCount++;
            }
        }

        // Displaying the Analysis
        System.out.println("INFO Count : " + infoCount);
        System.out.println("WARNING Count : " + warningCount);
        System.out.println("ERROR Count : " + errorCount);
    }
}
