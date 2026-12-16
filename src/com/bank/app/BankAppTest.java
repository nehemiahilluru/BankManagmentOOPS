package com.bank.app;

import com.bank.model.Account;
import com.bank.model.Address;
import com.bank.model.Bank;
import com.bank.model.Customer;
import com.bank.util.Status;

public class BankAppTest {
public static void main(String[] args) {
//	System.out.println(Status.getMessage(4));;
//	System.out.println(Validator.isValidName("Nehemiah"));
//    System.out.println(Validator.isValidName("Nehemiah123"));
//
//    System.out.println(Validator.isValidPhone("9876543210"));
//    System.out.println(Validator.isValidPhone("12345"));
//
//    System.out.println(Validator.isValidPincode("560001"));
//    System.out.println(Validator.isValidPincode("5600"));
//
//    System.out.println(Validator.isValidEmail("abc@gmail.com"));
//    System.out.println(Validator.isValidEmail("abc.com"));
//
//    System.out.println(Validator.isPositive(5000));
//    System.out.println(Validator.isPositive(-500));
	
//	 Address a1 = new Address(
//             "MG Road", "Bengaluru", "Karnataka", "560001");
//
//     Customer c1 = new Customer(
//             "Rahul", "9876543210", "rahul@gmail.com", a1);
//
//     Customer c2 = new Customer(
//             "Priya", "9876543211");
//
//     System.out.println(c1);
//     System.out.println("----------------");
//
//     System.out.println(c2);
//     System.out.println("----------------");
//
//     System.out.println("Same customer? " + c1.equals(c2));
//
//     System.out.println("Customer ID: " + c1.getCustomerId());
	
//	Transaction t1 = new Transaction(
//            Transaction.DEPOSIT,
//            2000,
//            7000,
//            "Salary");
//
//    Transaction t2 = new Transaction(
//            Transaction.WITHDRAW,
//            500,
//            6500,
//            "Shopping");
//
//    Transaction t3 = new Transaction(
//            Transaction.INTEREST,
//            100,
//            6600,
//            null);
//
//    System.out.println(t1);
//    System.out.println(t2);
//    System.out.println(t3);
//
//    System.out.println(
//            Transaction.typeName(Transaction.TRANSFER_IN));
	
//	 Address address = new Address(
//             "MG Road", "Bengaluru",
//             "Karnataka", "560001"
//     );
//
//     Customer customer = new Customer(
//             "Rahul", "9876543210",
//             "rahul@gmail.com", address
//     );
//
//     SavingsAccount account =
//             new SavingsAccount(customer, 10000);
//
//     System.out.println(account);
//
//     System.out.println("Balance: " + account.getBalance());
//
//     System.out.println("Available balance: "
//             + (account.getBalance() - SavingsAccount.MIN_BALANCE));
//
//     // Deposit
//     int result = account.deposit(2000);
//
//     System.out.println(Status.getMessage(result));
//
//     // Withdraw within limit
//     result = account.withdraw(5000);
//
//     System.out.println(Status.getMessage(result));
//
//     // Withdraw exceeding per-transaction limit
//     result = account.withdraw(25000);
//
//     System.out.println(Status.getMessage(result));
//
//     // Calculate interest
//     System.out.println("Monthly interest: "
//             + account.calculateInterest());
//
//     // Add interest
//     result = account.addInterest();
//
//     System.out.println(Status.getMessage(result));
//
//     System.out.println("Final balance: "
//             + account.getBalance());
//
//     // Print statement
//     account.printStatement();
	
//	 Address address = new Address(
//             "MG Road", "Bengaluru",
//             "Karnataka", "560001"
//     );
//
//     Customer customer = new Customer(
//             "Rahul", "9876543210",
//             "rahul@gmail.com", address
//     );
//
//     CurrentAccount account =
//             new CurrentAccount(customer, 5000);
//
//     System.out.println(account);
//
//     System.out.println("Opening balance: "
//             + account.getBalance());
//
//     System.out.println("Available balance: "
//             + (account.getBalance()
//             + CurrentAccount.OVERDRAFT_LIMIT));
//
//     // Withdraw 9000
//     int result = account.withdraw(9000);
//
//     System.out.println(Status.getMessage(result));
//
//     System.out.println("Balance after withdrawal: "
//             + account.getBalance());
//
//     // Withdraw another 2000
//     result = account.withdraw(2000);
//
//     System.out.println(Status.getMessage(result));
//
//     System.out.println("Final balance: "
//             + account.getBalance());
//
//     account.printStatement();
	
	Bank bank = new Bank("ABC Bank");

    Address address = new Address(
            "MG Road", "Bengaluru",
            "Karnataka", "560001"
    );

    Customer c1 = new Customer(
            "Rahul", "9876543210",
            "rahul@gmail.com", address
    );

    Customer c2 = new Customer(
            "Priya", "9876543211",
            "priya@gmail.com", address
    );

    // Add customers
    System.out.println(Status.getMessage(
            bank.addCustomer(c1)));

    System.out.println(Status.getMessage(
            bank.addCustomer(c2)));

    // Open savings account
    int result = bank.openSavingsAccount(
            c1.getCustomerId(), 10000);

    System.out.println(Status.getMessage(result));

    Account a1 = bank.getLastCreatedAccount();

    // Open current account
    result = bank.openCurrentAccount(
            c2.getCustomerId(), 5000);

    System.out.println(Status.getMessage(result));

    Account a2 = bank.getLastCreatedAccount();

    // Deposit
    result = bank.deposit(a1.getAccountNumber(), 2000);

    System.out.println(Status.getMessage(result));

    // Transfer
    result = bank.transfer(
            a1.getAccountNumber(),
            a2.getAccountNumber(),
            3000
    );

    System.out.println(Status.getMessage(result));

    // Display all accounts
    bank.displayAllAccounts();

    // Total deposits
    System.out.println("Total balances: "
            + bank.getTotalDeposits());

    // Apply interest
    int count = bank.applyMonthlyInterest();

    System.out.println("Accounts receiving interest: " + count);
}
}

