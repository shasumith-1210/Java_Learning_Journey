// Topic - 1 : Bank Transaction Validator
/*
 * BANK TRANSACTION VALIDATOR
 * Validate deposit and withdrawal requests using a custom exception.
 */
class TransactionException extends Exception {
    TransactionException(String message) { super(message); }
}
public class BankTransactionValidator {
    static double balance = 2500;

    static void withdraw(double amount) throws TransactionException {
        if (amount <= 0) throw new TransactionException("Amount must be positive.");
        if (amount > balance) throw new TransactionException("Insufficient balance.");
        balance -= amount;
    }

    public static void main(String[] args) {
        try {
            withdraw(3000);
        } catch (TransactionException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Balance: " + balance);
    }
}
