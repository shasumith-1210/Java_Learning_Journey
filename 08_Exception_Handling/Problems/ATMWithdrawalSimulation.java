// Topic - 10 : ATM Withdrawal Simulation
/*
 * ATM WITHDRAWAL SIMULATION
 * Validate withdrawal amount, denomination, and available balance.
 */
class AtmException extends Exception {
    AtmException(String message) { super(message); }
}
public class ATMWithdrawalSimulation {
    static int balance = 5000;

    static void withdraw(int amount) throws AtmException {
        if (amount <= 0 || amount % 100 != 0)
            throw new AtmException("Enter a positive amount in multiples of 100.");
        if (amount > balance) throw new AtmException("Insufficient balance.");
        balance -= amount;
    }

    public static void main(String[] args) {
        try {
            withdraw(1200);
            System.out.println("Withdrawal successful.");
        } catch (AtmException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Remaining balance: " + balance);
    }
}
