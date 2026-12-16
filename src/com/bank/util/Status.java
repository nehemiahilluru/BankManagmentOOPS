 package com.bank.util;

public final class Status {

    public static final int SUCCESS = 0;
    public static final int INVALID_AMOUNT = 1;
    public static final int INSUFFICIENT_FUNDS = 2;
    public static final int ACCOUNT_NOT_FOUND = 3;
    public static final int ACCOUNT_CLOSED = 4;
    public static final int BELOW_MIN_OPENING = 5;
    public static final int LIMIT_EXCEEDED = 6;
    public static final int CUSTOMER_NOT_FOUND = 7;
    public static final int SAME_ACCOUNT = 8;
    public static final int NON_ZERO_BALANCE = 9;
    public static final int DUPLICATE = 10;
    public static final int INVALID_INPUT = 11;

    private Status() {
        // Prevent object creation
    }

    public static String getMessage(int code) {

        switch (code) {

            case SUCCESS:
                return "Operation successful";

            case INVALID_AMOUNT:
                return "Invalid amount";

            case INSUFFICIENT_FUNDS:
                return "Insufficient funds";

            case ACCOUNT_NOT_FOUND:
                return "Account not found";

            case ACCOUNT_CLOSED:
                return "Account is closed";

            case BELOW_MIN_OPENING:
                return "Opening balance is below minimum requirement";

            case LIMIT_EXCEEDED:
                return "Transaction limit exceeded";

            case CUSTOMER_NOT_FOUND:
                return "Customer not found";

            case SAME_ACCOUNT:
                return "Cannot transfer to the same account";

            case NON_ZERO_BALANCE:
                return "Account balance must be zero before closing";

            case DUPLICATE:
                return "Customer already exists";

            case INVALID_INPUT:
                return "Invalid input";

            default:
                return "Unknown error";
        }
    }
}
