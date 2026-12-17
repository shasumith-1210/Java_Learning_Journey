// Topic - 9 : Custom Exceptions
/*
 * CUSTOM EXCEPTIONS
 * A custom exception represents an application-specific error condition.
 */
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class Wallet {
    private double balance = 500;

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient wallet balance.");
        }
        balance -= amount;
    }
}

public class CustomExceptions {
    public static void main(String[] args) {
        Wallet wallet = new Wallet();
        try {
            wallet.withdraw(700);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
