
package com.bank.model;

import com.bank.util.Status;

public abstract class Account implements Reportable {

    private static int accountCounter = 100000;

    private final int accountNumber;

    private Customer owner;
    private double balance;
    private boolean active;

    protected static final int MAX_TXN = 50;

    private Transaction[] transactions =
            new Transaction[MAX_TXN];

    private int txnCount;

    public static final double MAX_DEPOSIT = 100000;

    // Constructor
    public Account(Customer owner, double openingBalance) {

        this.accountNumber = ++accountCounter;
        this.owner = owner;
        this.balance = openingBalance;
        this.active = true;
        this.txnCount = 0;

        addTransaction(
                new Transaction(
                        Transaction.DEPOSIT,
                        openingBalance,
                        balance,
                        "Opening balance"
                )
        );
    }

    // Abstract methods
    public abstract String getAccountType();

    protected abstract double getMinimumBalance();

    protected abstract double getAvailableBalance();

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public Customer getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return active;
    }

    public int getTxnCount() {
        return txnCount;
    }

    // Method overloading
    public int deposit(double amount) {

        return deposit(amount, "Cash deposit");
    }

    public int deposit(double amount, String remark) {

        if (!active) {
            return Status.ACCOUNT_CLOSED;
        }

        if (amount <= 0) {
            return Status.INVALID_AMOUNT;
        }

        if (amount > MAX_DEPOSIT) {
            return Status.LIMIT_EXCEEDED;
        }

        credit(amount, Transaction.DEPOSIT, remark);

        return Status.SUCCESS;
    }

    // Withdraw money
    public int withdraw(double amount) {

        if (!active) {
            return Status.ACCOUNT_CLOSED;
        }

        if (amount <= 0) {
            return Status.INVALID_AMOUNT;
        }

        if (amount > getAvailableBalance()) {
            return Status.INSUFFICIENT_FUNDS;
        }

        debit(amount, Transaction.WITHDRAW, "Cash withdrawal");

        return Status.SUCCESS;
    }

    // Transfer money to another account
    public int transfer(Account target, double amount) {

        if (target == null) {
            return Status.ACCOUNT_NOT_FOUND;
        }

        if (this == target) {
            return Status.SAME_ACCOUNT;
        }

        if (!this.active || !target.active) {
            return Status.ACCOUNT_CLOSED;
        }

        if (amount <= 0) {
            return Status.INVALID_AMOUNT;
        }

        if (amount > getAvailableBalance()) {
            return Status.INSUFFICIENT_FUNDS;
        }

        // Both accounts are validated before changing balances
        this.debit(
                amount,
                Transaction.TRANSFER_OUT,
                "Transferred to account " + target.accountNumber
        );

        target.credit(
                amount,
                Transaction.TRANSFER_IN,
                "Received from account " + this.accountNumber
        );

        return Status.SUCCESS;
    }

    // Close account
    public int close() {

        if (!active) {
            return Status.ACCOUNT_CLOSED;
        }

        if (balance != 0) {
            return Status.NON_ZERO_BALANCE;
        }

        active = false;

        return Status.SUCCESS;
    }

    // Credit money
    protected void credit(double amount, int type, String remark) {

        balance = balance + amount;

        addTransaction(
                new Transaction(type, amount, balance, remark)
        );
    }

    // Debit money
    protected void debit(double amount, int type, String remark) {

        balance = balance - amount;

        addTransaction(
                new Transaction(type, amount, balance, remark)
        );
    }

    // Add transaction to transaction array
    private void addTransaction(Transaction transaction) {

        if (txnCount < MAX_TXN) {

            transactions[txnCount] = transaction;
            txnCount++;

        } else {

            for (int i = 0; i < MAX_TXN - 1; i++) {

                transactions[i] = transactions[i + 1];
            }

            transactions[MAX_TXN - 1] = transaction;
        }
    }

    // Get the latest n transactions
    public Transaction[] getLastTransactions(int n) {

        if (n <= 0 || txnCount == 0) {
            return new Transaction[0];
        }

        int count = n;

        if (count > txnCount) {
            count = txnCount;
        }

        Transaction[] result = new Transaction[count];

        int startIndex = txnCount - count;

        for (int i = 0; i < count; i++) {

            result[i] = transactions[startIndex + i];
        }

        return result;
    }

    // Generate account statement
    @Override
    public String generateStatement() {

        String statement = "";

        statement = statement + "========== ACCOUNT STATEMENT ==========\n";
        statement = statement + "Account Number: " + accountNumber + "\n";
        statement = statement + "Account Holder: " + owner.getName() + "\n";
        statement = statement + "Account Type: " + getAccountType() + "\n";
        statement = statement + "---------------------------------------\n";

        for (int i = 0; i < txnCount; i++) {

            statement = statement + transactions[i] + "\n";
        }

        statement = statement + "---------------------------------------\n";
        statement = statement + "Available Balance: " + balance + "\n";
        statement = statement + "Account Status: "
                + (active ? "Active" : "Closed") + "\n";

        statement = statement + "=======================================\n";

        return statement;
    }

    // Object class methods
    @Override
    public String toString() {

        return "Account Number: " + accountNumber
                + ", Owner: " + owner.getName()
                + ", Type: " + getAccountType()
                + ", Balance: " + balance
                + ", Active: " + active;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj instanceof Account) {

            Account other = (Account) obj;

            return this.accountNumber == other.accountNumber;
        }

        return false;
    }

    @Override
    public int hashCode() {

        return accountNumber;
    }
}
