package bank.accounts;

import bank.customers.Customer;

public class CurrentAccount extends Account {

    public CurrentAccount(Customer customer, int accountNumber, double initialBalance) {
        super(customer, accountNumber, initialBalance);
    }

    @Override
    public void accountType() {
        System.out.println("Account Type: Current Account");
    }
}
