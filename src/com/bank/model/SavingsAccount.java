
package com.bank.model;

import com.bank.util.Status;

public class SavingsAccount extends Account implements InterestBearing {

    public static final double INTEREST_RATE = 4.0;
    public static final double MIN_BALANCE = 1000;
    public static final double MAX_WITHDRAW_PER_TXN = 20000;

    // Constructor
    public SavingsAccount(Customer owner, double openingBalance) {

        super(owner, openingBalance);
    }

    // Method overriding
    @Override
    public String getAccountType() {

        return "Savings";
    }

    @Override
    protected double getMinimumBalance() {

        return MIN_BALANCE;
    }

    @Override
    protected double getAvailableBalance() {

        double available = getBalance() - MIN_BALANCE;

        if (available < 0) {
            return 0;
        }

        return available;
    }

    // Method overriding
    @Override
    public int withdraw(double amount) {

        if (amount > MAX_WITHDRAW_PER_TXN) {
            return Status.LIMIT_EXCEEDED;
        }

        return super.withdraw(amount);
    }

    // InterestBearing interface implementation
    @Override
    public double calculateInterest() {

        return getBalance() * INTEREST_RATE / 100 / 12;
    }

    @Override
    public int addInterest() {

        if (!isActive()) {
            return Status.ACCOUNT_CLOSED;
        }

        double interest = calculateInterest();

        if (interest <= 0) {
            return Status.INVALID_AMOUNT;
        }

        credit(
                interest,
                Transaction.INTEREST,
                "Monthly interest credited"
        );

        return Status.SUCCESS;
    }

    @Override
    public String toString() {

        return super.toString()
                + ", Interest Rate: " + INTEREST_RATE + "%";
    }
}
