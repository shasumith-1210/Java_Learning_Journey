// Topic - 2 : Fields and Methods

/*
 * FIELDS AND METHODS
 *
 * Fields store the state of an object.
 * Methods define the behaviour that an object can perform.
 */

class BankAccount {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance += amount;
    }

    void displayBalance() {
        System.out.println(accountHolder + " Balance : Rs. " + balance);
    }
}

public class FieldsAndMethods {
    public static void main(String[] args) {
        // Creating and Initializing an Account
        BankAccount account = new BankAccount();
        account.accountHolder = "Riya";
        account.balance = 1500;

        // Calling Behaviour
        account.deposit(500);
        account.displayBalance();
    }
}
