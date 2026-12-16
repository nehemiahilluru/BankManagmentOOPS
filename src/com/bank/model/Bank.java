
package com.bank.model;

import com.bank.util.Status;

public class Bank {

    private String bankName;

    private Customer[] customers = new Customer[5];
    private Account[] accounts = new Account[5];

    private int customerCount;
    private int accountCount;

    private Account lastCreatedAccount;

    public static final int MAX_ACCOUNTS_PER_CUSTOMER = 3;

    // Constructor
    public Bank(String bankName) {

        if (bankName == null || bankName.trim().length() == 0) {
            this.bankName = "Default Bank";
        } else {
            this.bankName = bankName.trim();
        }
    }

    // Getter
    public String getBankName() {
        return bankName;
    }

    // Add customer
    public int addCustomer(Customer customer) {

        if (customer == null) {
            return Status.INVALID_INPUT;
        }

        if (findCustomer(customer.getCustomerId()) != null) {
            return Status.DUPLICATE;
        }

        for (int i = 0; i < customerCount; i++) {

            if (customers[i].getPhone().equals(customer.getPhone())) {
                return Status.DUPLICATE;
            }
        }

        if (customerCount == customers.length) {
            expandCustomerArray();
        }

        customers[customerCount] = customer;
        customerCount++;

        return Status.SUCCESS;
    }

    // Find customer using customer ID
    public Customer findCustomer(int customerId) {

        for (int i = 0; i < customerCount; i++) {

            if (customers[i].getCustomerId() == customerId) {
                return customers[i];
            }
        }

        return null;
    }

    // Open Savings Account
    public int openSavingsAccount(int customerId, double openingBalance) {

        Customer customer = findCustomer(customerId);

        if (customer == null) {
            return Status.CUSTOMER_NOT_FOUND;
        }

        if (countAccountsOf(customerId) >= MAX_ACCOUNTS_PER_CUSTOMER) {
            return Status.LIMIT_EXCEEDED;
        }

        if (openingBalance < SavingsAccount.MIN_BALANCE) {
            return Status.BELOW_MIN_OPENING;
        }

        SavingsAccount account =
                new SavingsAccount(customer, openingBalance);

        addAccount(account);

        lastCreatedAccount = account;

        return Status.SUCCESS;
    }

    // Open Current Account
    public int openCurrentAccount(int customerId, double openingBalance) {

        Customer customer = findCustomer(customerId);

        if (customer == null) {
            return Status.CUSTOMER_NOT_FOUND;
        }

        if (countAccountsOf(customerId) >= MAX_ACCOUNTS_PER_CUSTOMER) {
            return Status.LIMIT_EXCEEDED;
        }

        if (openingBalance < CurrentAccount.MIN_OPENING) {
            return Status.BELOW_MIN_OPENING;
        }

        CurrentAccount account =
                new CurrentAccount(customer, openingBalance);

        addAccount(account);

        lastCreatedAccount = account;

        return Status.SUCCESS;
    }

    // Add account to the bank
    private void addAccount(Account account) {

        if (accountCount == accounts.length) {
            expandAccountArray();
        }

        accounts[accountCount] = account;
        accountCount++;
    }

    // Find account using account number
    public Account findAccount(int accountNumber) {

        for (int i = 0; i < accountCount; i++) {

            if (accounts[i].getAccountNumber() == accountNumber) {
                return accounts[i];
            }
        }

        return null;
    }

    // Deposit money
    public int deposit(int accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return Status.ACCOUNT_NOT_FOUND;
        }

        return account.deposit(amount);
    }

    // Withdraw money
    public int withdraw(int accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return Status.ACCOUNT_NOT_FOUND;
        }

        return account.withdraw(amount);
    }

    // Transfer money
    public int transfer(int sourceAccountNumber,
                        int targetAccountNumber,
                        double amount) {

        Account source = findAccount(sourceAccountNumber);
        Account target = findAccount(targetAccountNumber);

        if (source == null || target == null) {
            return Status.ACCOUNT_NOT_FOUND;
        }

        return source.transfer(target, amount);
    }

    // Close account
    public int closeAccount(int accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return Status.ACCOUNT_NOT_FOUND;
        }

        return account.close();
    }

    // Count accounts belonging to a customer
    public int countAccountsOf(int customerId) {

        int count = 0;

        for (int i = 0; i < accountCount; i++) {

            if (accounts[i].getOwner().getCustomerId() == customerId) {
                count++;
            }
        }

        return count;
    }

    // Get all accounts belonging to a customer
    public Account[] getAccountsOf(int customerId) {

        int count = countAccountsOf(customerId);

        Account[] result = new Account[count];

        int index = 0;

        for (int i = 0; i < accountCount; i++) {

            if (accounts[i].getOwner().getCustomerId() == customerId) {

                result[index] = accounts[i];
                index++;
            }
        }

        return result;
    }

    // Apply monthly interest to eligible accounts
    public int applyMonthlyInterest() {

        int successCount = 0;

        for (int i = 0; i < accountCount; i++) {

            Account account = accounts[i];

            if (account.isActive()
                    && account instanceof InterestBearing) {

                InterestBearing interestAccount =
                        (InterestBearing) account;

                int result = interestAccount.addInterest();

                if (result == Status.SUCCESS) {
                    successCount++;
                }
            }
        }

        return successCount;
    }

    // Calculate total balance in active accounts
    public double getTotalDeposits() {

        double total = 0;

        for (int i = 0; i < accountCount; i++) {

            if (accounts[i].isActive()) {
                total = total + accounts[i].getBalance();
            }
        }

        return total;
    }

    // Display all accounts
    public void displayAllAccounts() {

        System.out.println("========== " + bankName + " ==========");

        if (accountCount == 0) {
            System.out.println("No accounts available.");
            return;
        }

        for (int i = 0; i < accountCount; i++) {

            System.out.println(accounts[i]);
            System.out.println("----------------------------------");
        }
    }

    // Get last created account
    public Account getLastCreatedAccount() {
        return lastCreatedAccount;
    }

    // Expand customer array manually
    private void expandCustomerArray() {

        Customer[] temp = new Customer[customers.length * 2];

        for (int i = 0; i < customers.length; i++) {
            temp[i] = customers[i];
        }

        customers = temp;
    }

    // Expand account array manually
    private void expandAccountArray() {

        Account[] temp = new Account[accounts.length * 2];

        for (int i = 0; i < accounts.length; i++) {
            temp[i] = accounts[i];
        }

        accounts = temp;
    }
}
