
package com.bank.model;

public class CurrentAccount extends Account {

    public static final double MIN_OPENING = 5000;
    public static final double OVERDRAFT_LIMIT = 5000;

    // Constructor
    public CurrentAccount(Customer owner, double openingBalance) {

        super(owner, openingBalance);
    }

    // Abstract method implementation
    @Override
    public String getAccountType() {

        return "Current";
    }

    @Override
    protected double getMinimumBalance() {

        return -OVERDRAFT_LIMIT;
    }

    @Override
    protected double getAvailableBalance() {

        return getBalance() + OVERDRAFT_LIMIT;
    }

    @Override
    public String toString() {

        return super.toString()
                + ", Overdraft Limit: " + OVERDRAFT_LIMIT;
    }
}
