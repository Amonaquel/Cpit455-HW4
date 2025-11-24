import java.time.LocalDateTime;

// Simple Logger for Sarie transactions
class Logger {
    public static void log(String message) {
        System.out.println(LocalDateTime.now() + " | " + message);
    }
}