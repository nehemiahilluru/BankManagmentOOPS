
package com.bank.model;

import java.time.LocalDateTime;

public final class Transaction {

    // Transaction type constants
    public static final int DEPOSIT = 1;
    public static final int WITHDRAW = 2;
    public static final int TRANSFER_IN = 3;
    public static final int TRANSFER_OUT = 4;
    public static final int INTEREST = 5;

    // Auto-generated transaction ID
    private static int txnCounter = 5000;

    private final int txnId;
    private final int type;
    private final double amount;
    private final double balanceAfter;
    private final String timestamp;
    private final String remark;

    // Constructor
    public Transaction(int type, double amount,
                       double balanceAfter, String remark) {

        this.txnId = ++txnCounter;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now().toString();

        if (remark == null || remark.trim().length() == 0) {
            this.remark = "-";
        } else {
            this.remark = remark.trim();
        }
    }

    // Getters
    public int getTxnId() {
        return txnId;
    }

    public int getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getRemark() {
        return remark;
    }

    // Convert transaction type into readable text
    public static String typeName(int type) {

        switch (type) {

            case DEPOSIT:
                return "Deposit";

            case WITHDRAW:
                return "Withdraw";

            case TRANSFER_IN:
                return "Transfer In";

            case TRANSFER_OUT:
                return "Transfer Out";

            case INTEREST:
                return "Interest";

            default:
                return "Unknown";
        }
    }

    @Override
    public String toString() {

        return "[" + txnId + "] "
                + timestamp + " | "
                + typeName(type) + " | "
                + amount + " | Bal: "
                + balanceAfter + " | "
                + remark;
    }
}
