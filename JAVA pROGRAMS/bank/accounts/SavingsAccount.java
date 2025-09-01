package bank.accounts;

import bank.customers.Customer;

public class SavingsAccount extends Account {

    public SavingsAccount(Customer customer, int accountNumber, double initialBalance) {
        super(customer, accountNumber, initialBalance);
    }

    @Override
    public void accountType() {
        System.out.println("Account Type: Savings Account");
    }
}
