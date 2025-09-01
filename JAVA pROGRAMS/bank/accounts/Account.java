package bank.accounts;

import bank.customers.Customer;

public abstract class Account {
    protected Customer customer;
    protected int accountNumber;
    public double balance;

    public Account(Customer customer, int accountNumber, double initialBalance) {
        this.customer = customer;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public abstract void accountType();

    public void displayAccountInfo() {
        customer.displayCustomer();
        System.out.println("Account No: " + accountNumber + ", Balance: " + balance);
    }
}
