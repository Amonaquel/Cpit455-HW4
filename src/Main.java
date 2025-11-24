
// --- Main class ---
public class Main {
    public static void main(String[] args) {
        SariePaymentService service = new SariePaymentService();

        // Valid transaction
        System.out.println(service.transfer("1234567890123456", "9876543210987654", 2500.50));

        // Invalid account
        System.out.println(service.transfer("abc123", "9876543210987654", 1500.00));

        // Invalid amount
        System.out.println(service.transfer("1234567890123456", "9876543210987654", -100.00));
    }
}
