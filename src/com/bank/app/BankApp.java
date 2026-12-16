
package com.bank.app;

import java.util.Scanner;

import com.bank.model.*;
import com.bank.util.Status;
import com.bank.util.Validator;

public class BankApp {

    private static Scanner sc = new Scanner(System.in);

    private static Bank bank = new Bank("ABC Bank");

    public static void main(String[] args) {

        int choice;

        System.out.println("==================================");
        System.out.println("     WELCOME TO ABC BANK");
        System.out.println("==================================");

        while (true) {

            displayMenu();

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    openSavingsAccount();
                    break;

                case 3:
                    openCurrentAccount();
                    break;

                case 4:
                    depositMoney();
                    break;

                case 5:
                    withdrawMoney();
                    break;

                case 6:
                    transferMoney();
                    break;

                case 7:
                    showMiniStatement();
                    break;

                case 8:
                    bank.displayAllAccounts();
                    break;

                case 9:
                    applyMonthlyInterest();
                    break;

                case 10:
                    closeAccount();
                    break;

                case 0:
                    System.out.println("Thank you for using ABC Bank!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid menu choice.");
            }
        }
    }

    // Display menu
    private static void displayMenu() {

        System.out.println("\n========== ABC BANK ==========");
        System.out.println("1. Add Customer");
        System.out.println("2. Open Savings Account");
        System.out.println("3. Open Current Account");
        System.out.println("4. Deposit Money");
        System.out.println("5. Withdraw Money");
        System.out.println("6. Transfer Money");
        System.out.println("7. Show Mini Statement");
        System.out.println("8. Show All Accounts");
        System.out.println("9. Apply Monthly Interest");
        System.out.println("10. Close Account");
        System.out.println("0. Exit");
        System.out.println("==============================");
    }

    // Add customer
    private static void addCustomer() {

        System.out.println("\n--- Add Customer ---");

        String name;

        do {
            name = readText("Enter customer name: ");

            if (!Validator.isValidName(name)) {
                System.out.println("Invalid name. Enter 3-40 letters/spaces.");
            }

        } while (!Validator.isValidName(name));

        String phone;

        do {
            phone = readText("Enter phone number: ");

            if (!Validator.isValidPhone(phone)) {
                System.out.println("Phone must contain exactly 10 digits.");
            }

        } while (!Validator.isValidPhone(phone));

        String email;

        do {
            email = readText("Enter Gmail address: ");

            if (!Validator.isValidEmail(email)) {
                System.out.println("Enter a valid Gmail address.");
            }

        } while (!Validator.isValidEmail(email));

        String street = readNonEmptyText("Enter street: ");

        String city = readNonEmptyText("Enter city: ");

        String state = readNonEmptyText("Enter state: ");

        String pincode;

        do {
            pincode = readText("Enter 6-digit pincode: ");

            if (!Validator.isValidPincode(pincode)) {
                System.out.println("Invalid pincode.");
            }

        } while (!Validator.isValidPincode(pincode));

        Address address = new Address(street, city, state, pincode);

        Customer customer = new Customer(
                name, phone, email, address);

        int result = bank.addCustomer(customer);

        System.out.println(Status.getMessage(result));

        if (result == Status.SUCCESS) {
            System.out.println("Customer ID: " + customer.getCustomerId());
        }
    }

    // Open Savings Account
    private static void openSavingsAccount() {

        System.out.println("\n--- Open Savings Account ---");

        int customerId = readInt("Enter customer ID: ");

        double amount;

        do {
            amount = readDouble("Enter opening balance (minimum 1000): ");

            if (amount < SavingsAccount.MIN_BALANCE) {
                System.out.println("Minimum opening balance is 1000.");
            }

        } while (amount < SavingsAccount.MIN_BALANCE);

        int result = bank.openSavingsAccount(customerId, amount);

        System.out.println(Status.getMessage(result));

        if (result == Status.SUCCESS) {
            System.out.println("Account Number: "
                    + bank.getLastCreatedAccount().getAccountNumber());
        }
    }

    // Open Current Account
    private static void openCurrentAccount() {

        System.out.println("\n--- Open Current Account ---");

        int customerId = readInt("Enter customer ID: ");

        double amount;

        do {
            amount = readDouble("Enter opening balance (minimum 5000): ");

            if (amount < CurrentAccount.MIN_OPENING) {
                System.out.println("Minimum opening balance is 5000.");
            }

        } while (amount < CurrentAccount.MIN_OPENING);

        int result = bank.openCurrentAccount(customerId, amount);

        System.out.println(Status.getMessage(result));

        if (result == Status.SUCCESS) {
            System.out.println("Account Number: "
                    + bank.getLastCreatedAccount().getAccountNumber());
        }
    }

    // Deposit money
    private static void depositMoney() {

        System.out.println("\n--- Deposit Money ---");

        int accountNumber = readInt("Enter account number: ");

        double amount = readDouble("Enter deposit amount: ");

        int result = bank.deposit(accountNumber, amount);

        System.out.println(Status.getMessage(result));
    }

    // Withdraw money
    private static void withdrawMoney() {

        System.out.println("\n--- Withdraw Money ---");

        int accountNumber = readInt("Enter account number: ");

        double amount = readDouble("Enter withdrawal amount: ");

        int result = bank.withdraw(accountNumber, amount);

        System.out.println(Status.getMessage(result));
    }

    // Transfer money
    private static void transferMoney() {

        System.out.println("\n--- Transfer Money ---");

        int source = readInt("Enter source account number: ");

        int target = readInt("Enter target account number: ");

        double amount = readDouble("Enter transfer amount: ");

        int result = bank.transfer(source, target, amount);

        System.out.println(Status.getMessage(result));
    }

    // Mini statement
    private static void showMiniStatement() {

        System.out.println("\n--- Mini Statement ---");

        int accountNumber = readInt("Enter account number: ");

        Account account = bank.findAccount(accountNumber);

        if (account == null) {
            System.out.println(Status.getMessage(
                    Status.ACCOUNT_NOT_FOUND));
            return;
        }

        Transaction[] transactions = account.getLastTransactions(5);

        System.out.println("Account Holder: "
                + account.getOwner().getName());

        System.out.println("Account Number: "
                + account.getAccountNumber());

        System.out.println("Account Type: "
                + account.getAccountType());

        System.out.println("----------------------------------");

        for (int i = 0; i < transactions.length; i++) {
            System.out.println(transactions[i]);
        }

        System.out.println("----------------------------------");

        System.out.println("Current Balance: " + account.getBalance());
    }

    // Apply interest
    private static void applyMonthlyInterest() {

        System.out.println("\n--- Monthly Interest ---");

        int count = bank.applyMonthlyInterest();

        System.out.println("Interest applied to "
                + count + " savings account(s).");
    }

    // Close account
    private static void closeAccount() {

        System.out.println("\n--- Close Account ---");

        int accountNumber = readInt("Enter account number: ");

        int result = bank.closeAccount(accountNumber);

        System.out.println(Status.getMessage(result));
    }

    // Read integer safely
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {

                int value = sc.nextInt();
                sc.nextLine();

                return value;
            }

            System.out.println("Invalid input. Enter an integer.");

            sc.nextLine();
        }
    }

    // Read double safely
    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextDouble()) {

                double value = sc.nextDouble();
                sc.nextLine();

                return value;
            }

            System.out.println("Invalid input. Enter a numeric value.");

            sc.nextLine();
        }
    }

    // Read text
    private static String readText(String message) {

        System.out.print(message);

        return sc.nextLine().trim();
    }

    // Read non-empty text
    private static String readNonEmptyText(String message) {

        String value;

        do {
            value = readText(message);

            if (!Validator.isNotEmpty(value)) {
                System.out.println("This field cannot be empty.");
            }

        } while (!Validator.isNotEmpty(value));

        return value;
    }
}
