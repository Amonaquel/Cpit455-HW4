
// Sarie Payment Service Example
class SariePaymentService {

    public String transfer(String fromAccount, String toAccount, double amount) {
        // 1. Validate inputs
        if (!isValidAccount(fromAccount) || !isValidAccount(toAccount)) {
            Logger.log("Invalid account format attempt.");
            return "ERROR: Invalid request"; // Generic, no disclosure
        }

        if (amount <= 0) {
            Logger.log("Invalid transfer amount from account: " + maskAccount(fromAccount));
            return "ERROR: Invalid request"; // Generic
        }

        // 2. Simulate transfer
        Logger.log("SUCCESS | From: " + maskAccount(fromAccount) +
                " | To: " + maskAccount(toAccount) +
                " | Amount: " + amount);

        // 3. User-facing response hides internal details
        return "SUCCESS: Transaction completed securely.";
    }

    // Helper: Validate account format (Sarie = 14-18 digits, simplified here)
    private boolean isValidAccount(String account) {
        return account != null && account.matches("\\d{14,18}");
    }

    // Helper: Mask account numbers for logs
    private String maskAccount(String account) {
        if (account.length() < 4) return "****";
        return "****" + account.substring(account.length() - 4);
    }
}
