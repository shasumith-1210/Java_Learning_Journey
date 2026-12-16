// Topic - 1 : Bank Account System

/*
 * BANK ACCOUNT SYSTEM
 *
 * This program models bank accounts using encapsulation,
 * constructors, validation, and object methods.
 */

class Account {
    private final String accountNumber;
    private String holder;
    private double balance;

    Account(String accountNumber, String holder, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holder = holder;
        this.balance = Math.max(0, openingBalance);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    void display() {
        System.out.println(accountNumber + " | " + holder + " | Rs. " + balance);
    }
}

public class BankAccountSystem {
    public static void main(String[] args) {
        // Creating and Updating an Account
        Account account = new Account("AC1001", "Aarav", 5000);
        account.deposit(1500);
        System.out.println("Withdrawal Successful : " + account.withdraw(2000));

        // Displaying Account Details
        account.display();
    }
}
