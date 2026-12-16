# Core Java OOP Project – Bank Management System

**Level:** Intermediate  
**Language:** Core Java  
**Application type:** Console-based  
**Project style:** Individual / team assignment

---

## 1. Project Overview

Build a console-based Bank Management System in which a bank can register customers and manage their Savings and Current accounts.

A customer can have multiple accounts. The system should support deposits, withdrawals, money transfers, transaction statements, account closure, and monthly interest for eligible accounts.

The main purpose of this project is to apply object-oriented programming concepts in a practical application.

### Main features

1. Register a new customer.
2. Store customer address details.
3. Open a Savings Account.
4. Open a Current Account.
5. Deposit money into an account.
6. Withdraw money from an account.
7. Transfer money between two accounts.
8. Display an account's mini statement.
9. Display all accounts.
10. Apply monthly interest to Savings Accounts.
11. Close an account when its balance is zero.

---

## 2. OOP Concepts Covered

| Concept | Where you will apply it |
|---|---|
| Class and Object | Customer, Address, Transaction, Bank and account classes |
| Encapsulation | Private fields and controlled access through methods |
| Constructor overloading | Customer constructors |
| Constructor chaining | `this()` in Customer |
| `static` members | ID counters, utility methods and constants |
| `final` members and classes | Account numbers, constants and Transaction |
| Inheritance | SavingsAccount and CurrentAccount extend Account |
| `super` keyword | Child constructors and overridden methods |
| Abstract class and methods | Account |
| Interfaces | Reportable and InterestBearing |
| Default interface method | Reportable.printStatement() |
| Method overloading | Account.deposit() |
| Method overriding | withdraw(), getAvailableBalance() and toString() |
| Runtime polymorphism | Bank stores different account types using Account references |
| `instanceof` and type casting | Applying interest to eligible accounts |
| Has-a relationship | Customer has an Address; Account has a Customer and transactions; Bank has customers and accounts |
| Object class methods | toString(), equals() and hashCode() |
| Packages and access modifiers | util, model and app packages |

---

## 3. Package and File Structure

Create the following project structure:

```text
BankProject/
└── src/
    └── com/bank/
        ├── util/
        │   ├── Status.java
        │   └── Validator.java
        │
        ├── model/
        │   ├── Reportable.java
        │   ├── InterestBearing.java
        │   ├── Address.java
        │   ├── Customer.java
        │   ├── Transaction.java
        │   ├── Account.java
        │   ├── SavingsAccount.java
        │   ├── CurrentAccount.java
        │   └── Bank.java
        │
        └── app/
            └── BankApp.java
```

### Package responsibilities

- **util:** Contains validation methods and operation status messages.
- **model:** Contains the business classes and interfaces.
- **app:** Contains the main method, menu, user input and output.

---

## 4. Class Relationship Diagram

```text
                    Reportable
                    <<interface>>
                         ▲
                         │ implements
                  +--------------+
                  |   Account    |
                  |  <<abstract>>|
                  +--------------+
                    ▲          ▲
             extends│          │extends
                    │          │
          +----------------+  +----------------+
          | SavingsAccount |  | CurrentAccount |
          +----------------+  +----------------+
                   │
                   │ implements
                   ▼
             InterestBearing
              <<interface>>


 Customer ───── has-a ─────► Address

 Account ────── has-a ─────► Customer
 Account ────── has-a ─────► Transaction[]

 Bank ───────── has-a ─────► Customer[]
 Bank ───────── has-a ─────► Account[]

 BankApp ────── uses ──────► Bank
 BankApp ────── uses ──────► Validator
 BankApp ────── uses ──────► Status
```

### How to understand the relationships

1. `SavingsAccount` and `CurrentAccount` are types of `Account`. They inherit the common account operations.
2. `Account` implements `Reportable`, so every account must provide a statement.
3. `SavingsAccount` implements `InterestBearing` because it supports interest calculation.
4. A `Customer` object stores an `Address` object.
5. An `Account` stores its owner and its transaction history.
6. `Bank` manages arrays of customers and accounts.
7. `BankApp` interacts with the user and calls the methods provided by the other classes.

---

## 5. Detailed Class Design

The following sections describe the responsibility, important fields, constructors and methods of every class. Use these descriptions as your implementation guide.

### 5.1 Status – `util` package

**Purpose:** Stores the result codes returned by banking operations and provides a readable message for each result.

Declare the class as `public final` and provide a private constructor.

**Constants**

| Constant | Value | Meaning |
|---|---:|---|
| SUCCESS | 0 | Operation completed successfully |
| INVALID_AMOUNT | 1 | Amount is invalid |
| INSUFFICIENT_FUNDS | 2 | Available balance is insufficient |
| ACCOUNT_NOT_FOUND | 3 | Account number does not exist |
| ACCOUNT_CLOSED | 4 | Account is inactive |
| BELOW_MIN_OPENING | 5 | Opening balance is below the required amount |
| LIMIT_EXCEEDED | 6 | A transaction or account limit was exceeded |
| CUSTOMER_NOT_FOUND | 7 | Customer ID does not exist |
| SAME_ACCOUNT | 8 | Source and destination accounts are the same |
| NON_ZERO_BALANCE | 9 | Account cannot be closed while its balance is not zero |
| DUPLICATE | 10 | Customer with the same phone number already exists |
| INVALID_INPUT | 11 | Input value is invalid |

**Method**

| Method | Responsibility |
|---|---|
| `getMessage(int code)` | Uses a switch statement and returns a readable message for the supplied status code. Return `"Unknown error"` for an unrecognized code. |

---

### 5.2 Validator – `util` package

**Purpose:** Provides reusable validation methods. Declare the class as `public final` with a private constructor.

All methods are `public static boolean`.

| Method | Responsibility |
|---|---|
| `isNotEmpty(String s)` | Returns false when the value is null or contains only blank spaces. |
| `isValidName(String s)` | Accepts names containing letters and spaces, with a length from 3 to 40 characters after trimming. |
| `isValidPhone(String s)` | Accepts exactly 10 digits. |
| `isValidPincode(String s)` | Accepts exactly 6 digits. |
| `isValidEmail(String s)` | Accepts only Gmail addresses with at least one character before `@gmail.com`. |
| `isPositive(double amount)` | Returns true only when the amount is greater than zero. |

**Email rule:** A valid example is `rahul@gmail.com`. Values such as `rahul@yahoo.com`, `@gmail.com` and `rahulgmail.com` are invalid.

---

### 5.3 Reportable – `model` package

**Purpose:** Defines the behaviour required to generate and display an account statement.

| Method | Type | Responsibility |
|---|---|---|
| `generateStatement()` | Abstract | Returns the account statement as a String. |
| `printStatement()` | Default | Prints the String returned by `generateStatement()`. |

`Account` implements this interface.

---

### 5.4 InterestBearing – `model` package

**Purpose:** Defines the operations required by an account that earns interest.

| Method | Responsibility |
|---|---|
| `calculateInterest()` | Calculates and returns one month's interest without changing the account balance. |
| `addInterest()` | Adds the calculated interest to the account and returns an operation status code. |

`SavingsAccount` implements this interface.

---

### 5.5 Address – `model` package

**Purpose:** Stores the address details of a customer.

**Fields**

| Field | Type | Description |
|---|---|---|
| `street` | String | Street or door details |
| `city` | String | City name |
| `state` | String | State name |
| `pincode` | String | Six-digit postal code |

Initialize the fields with `"NA"`.

**Constructor**

`Address(String street, String city, String state, String pincode)`

The constructor should initialize the fields by calling their respective setter methods.

**Methods**

| Method | Return type | Responsibility |
|---|---|---|
| `getStreet()` | String | Returns the street. |
| `getCity()` | String | Returns the city. |
| `getState()` | String | Returns the state. |
| `getPincode()` | String | Returns the pincode. |
| `setStreet(String s)` | boolean | Validates and updates the street. |
| `setCity(String s)` | boolean | Validates and updates the city. |
| `setState(String s)` | boolean | Validates and updates the state. |
| `setPincode(String s)` | boolean | Updates the pincode only when it contains six digits. |
| `toString()` | String | Returns the address in a readable single-line format. |

---

### 5.6 Customer – `model` package

**Purpose:** Stores customer details and the customer's address.

**Has-a relationship:** A Customer has an Address.

**Fields**

| Field | Type | Description |
|---|---|---|
| `idCounter` | static int | Generates customer IDs, starting from 1000. |
| `customerId` | final int | Unique customer ID. |
| `name` | String | Customer name. |
| `phone` | String | Ten-digit phone number. |
| `email` | String | Gmail address. |
| `address` | Address | Customer's address object. |

Use suitable initial default values for the fields.

**Constructors**

1. `Customer(String name, String phone, String email, Address address)`
   - Generates a new customer ID.
   - Initializes the details through setter methods.

2. `Customer(String name, String phone)`
   - Uses constructor chaining with `this()`.
   - Supplies a valid default Gmail address (`notprovided@gmail.com`) and a default Address object.

**Methods**

| Method | Return type | Responsibility |
|---|---|---|
| `getCustomerId()` | int | Returns the customer ID. |
| `getName()` | String | Returns the customer name. |
| `getPhone()` | String | Returns the phone number. |
| `getEmail()` | String | Returns the email address. |
| `getAddress()` | Address | Returns the Address object. |
| `setName(String name)` | boolean | Validates and updates the name. |
| `setPhone(String phone)` | boolean | Validates and updates the phone number. |
| `setEmail(String email)` | boolean | Validates and updates the Gmail address. |
| `setAddress(Address address)` | boolean | Updates the address when the supplied object is not null. |
| `toString()` | String | Returns the customer's details in a readable format. |
| `equals(Object o)` | boolean | Considers two Customer objects equal when their customer IDs match. |
| `hashCode()` | int | Returns a hash code based on the customer ID. |

Do not provide a setter for `customerId`.

---

### 5.7 Transaction – `model` package

**Purpose:** Represents one financial activity performed on an account. A transaction should not be modified after it is created.

Declare the class as `public final`. All instance fields should be `private final`.

**Transaction type constants**

| Constant | Value | Meaning |
|---|---:|---|
| `DEPOSIT` | 1 | Money deposited |
| `WITHDRAW` | 2 | Money withdrawn |
| `TRANSFER_IN` | 3 | Money received from another account |
| `TRANSFER_OUT` | 4 | Money sent to another account |
| `INTEREST` | 5 | Interest credited |

**Fields**

| Field | Type | Description |
|---|---|---|
| `txnCounter` | static int | Generates transaction IDs, starting from 5000. |
| `txnId` | final int | Unique transaction ID. |
| `type` | final int | Transaction type. |
| `amount` | final double | Transaction amount. |
| `balanceAfter` | final double | Account balance after the transaction. |
| `timestamp` | final String | Date and time of the transaction. |
| `remark` | final String | Short transaction description. |

**Constructor**

`Transaction(int type, double amount, double balanceAfter, String remark)`

The constructor should generate the transaction ID, capture the current date and time using `LocalDateTime.now()`, and initialize all fields. Store `"-"` when the remark is null or empty.

**Methods**

| Method | Return type | Responsibility |
|---|---|---|
| Getters for all instance fields | Appropriate type | Return the corresponding field. |
| `typeName(int type)` | static String | Converts a transaction type constant into a readable name using a switch statement. |
| `toString()` | String | Returns all transaction details in a readable single-line format. |

Provide no setters for transaction fields.

---

### 5.8 Account – `model` package

**Purpose:** Acts as the common parent for Savings and Current accounts. It contains the common account data and operations.

Declare `Account` as an abstract class that implements `Reportable`.

**Has-a relationships**
- An Account has a Customer as its owner.
- An Account has an array of Transaction objects.

**Fields**

| Field | Type | Description |
|---|---|---|
| `accountCounter` | static int | Generates account numbers, starting from 100000. |
| `accountNumber` | final int | Unique account number. |
| `owner` | Customer | Customer who owns the account. |
| `balance` | double | Current account balance. |
| `active` | boolean | Indicates whether the account is active. |
| `MAX_TXN` | protected static final int | Maximum transaction history size: 50. |
| `transactions` | Transaction[] | Stores the account's transaction history. |
| `txnCount` | int | Number of transactions currently stored. |
| `MAX_DEPOSIT` | public static final double | Maximum amount allowed in one deposit: 100000. |

**Constructor**

`Account(Customer owner, double openingBalance)`

The constructor should:
1. Generate a unique account number.
2. Store the owner.
3. Set the opening balance.
4. Mark the account as active.
5. Create and store an opening-balance transaction.

The Bank class checks the customer and opening balance before creating an account.

**Abstract methods**

| Method | Responsibility |
|---|---|
| `getAccountType()` | Returns the account type as a String. |
| `getMinimumBalance()` | Returns the minimum balance allowed for that account type. |
| `getAvailableBalance()` | Returns the amount currently available for withdrawal. |

**Concrete methods**

| Method | Return type | Responsibility |
|---|---|---|
| `getAccountNumber()` | int | Returns the account number. |
| `getOwner()` | Customer | Returns the account owner. |
| `getBalance()` | double | Returns the current balance. |
| `isActive()` | boolean | Returns whether the account is active. |
| `getTxnCount()` | int | Returns the number of stored transactions. |
| `deposit(double amount)` | int | Calls the second deposit method with the default remark `"Cash deposit"`. |
| `deposit(double amount, String remark)` | int | Checks account status and amount limits, credits the amount and records a deposit transaction. |
| `withdraw(double amount)` | int | Checks account status and available balance, debits the amount and records a withdrawal transaction. |
| `transfer(Account target, double amount)` | int | Validates both accounts and the amount, then records a transfer-out and transfer-in transaction. |
| `close()` | int | Closes an active account only when its balance is zero. |
| `credit(double amount, int type, String remark)` | protected void | Adds money to the balance and records the transaction. |
| `debit(double amount, int type, String remark)` | protected void | Subtracts money from the balance and records the transaction. |
| `addTransaction(Transaction transaction)` | private void | Adds a transaction. When the history is full, removes the oldest entry before adding the latest one. |
| `getLastTransactions(int n)` | Transaction[] | Returns a new array containing the latest requested transactions. |
| `generateStatement()` | String | Builds and returns the account statement, including account details, transaction history and final balance. |
| `toString()` | String | Returns the account's basic details in a readable format. |
| `equals(Object o)` | boolean | Compares Account objects using their account numbers. |
| `hashCode()` | int | Returns a hash code based on the account number. |

**Important account rules**

- An inactive account cannot be used for deposits, withdrawals or transfers.
- A deposit amount must be greater than zero and must not exceed `MAX_DEPOSIT`.
- A withdrawal must not exceed the available balance.
- A transfer must validate the source and destination before changing either balance.
- An account can be closed only when its balance is exactly zero.
- The transaction history stores only the latest 50 transactions.
- Do not provide a setter for the account number or balance.

---

### 5.9 SavingsAccount – `model` package

**Purpose:** Represents a savings account. It maintains a minimum balance and earns monthly interest.

Declaration: `SavingsAccount extends Account implements InterestBearing`

**Constants**

| Constant | Value | Description |
|---|---:|---|
| `INTEREST_RATE` | 4.0 | Annual interest rate in percentage. |
| `MIN_BALANCE` | 1000 | Minimum balance to maintain and minimum opening balance. |
| `MAX_WITHDRAW_PER_TXN` | 20000 | Maximum amount allowed in one withdrawal. |

**Constructor**

`SavingsAccount(Customer owner, double openingBalance)`

Calls the parent constructor using `super(owner, openingBalance)`.

**Methods**

| Method | Return type | Responsibility |
|---|---|---|
| `getAccountType()` | String | Returns `"Savings"`. |
| `getMinimumBalance()` | double | Returns `MIN_BALANCE`. |
| `getAvailableBalance()` | double | Returns the balance available after preserving the minimum balance. |
| `withdraw(double amount)` | int | Checks the per-transaction withdrawal limit, then calls `super.withdraw(amount)`. |
| `calculateInterest()` | double | Calculates one month's interest using the current balance and annual interest rate. |
| `addInterest()` | int | Checks account status, calculates interest, credits it and records an interest transaction. |
| `toString()` | String | Adds the interest rate to the parent account details. |

**Interest formula**

```text
Monthly Interest = Balance × Annual Interest Rate / 100 / 12
```

---

### 5.10 CurrentAccount – `model` package

**Purpose:** Represents a current account. It supports withdrawals using an overdraft facility.

Declaration: `CurrentAccount extends Account`

**Constants**

| Constant | Value | Description |
|---|---:|---|
| `MIN_OPENING` | 5000 | Minimum opening balance. |
| `OVERDRAFT_LIMIT` | 5000 | Maximum overdraft amount. |

**Constructor**

`CurrentAccount(Customer owner, double openingBalance)`

Calls the parent constructor using `super(owner, openingBalance)`.

**Methods**

| Method | Return type | Responsibility |
|---|---|---|
| `getAccountType()` | String | Returns `"Current"`. |
| `getMinimumBalance()` | double | Returns the negative overdraft limit. |
| `getAvailableBalance()` | double | Calculates the amount available, including the overdraft facility. |
| `toString()` | String | Adds the overdraft limit to the parent account details. |

The Bank class checks that the opening balance is at least `MIN_OPENING`.

---

### 5.11 Bank – `model` package

**Purpose:** Manages customers and accounts. It acts as the central class through which banking operations are performed.

**Has-a relationships**
- Bank has an array of Customer objects.
- Bank has an array of Account references. These references can point to SavingsAccount or CurrentAccount objects.

**Fields**

| Field | Type | Description |
|---|---|---|
| `bankName` | String | Name of the bank. |
| `customers` | Customer[] | Stores registered customers. Initial capacity: 5. |
| `customerCount` | int | Number of customers stored. |
| `accounts` | Account[] | Stores all opened accounts. Initial capacity: 5. |
| `accountCount` | int | Number of accounts stored. |
| `lastCreatedAccount` | Account | Stores the most recently created account. |
| `MAX_ACCOUNTS_PER_CUSTOMER` | public static final int | Maximum of 3 accounts per customer. |

**Constructor**

`Bank(String bankName)`

Stores the bank name. Use `"Java Bank"` when the supplied name is invalid.

**Methods**

| Method | Return type | Responsibility |
|---|---|---|
| `addCustomer(Customer c)` | int | Validates the customer, checks for duplicate phone numbers, stores the customer and returns a status code. |
| `findCustomer(int id)` | Customer | Searches for a customer using the customer ID. Returns null when not found. |
| `openSavingsAccount(int customerId, double opening)` | int | Finds the customer, checks account limits and minimum opening balance, creates and stores a SavingsAccount. |
| `openCurrentAccount(int customerId, double opening)` | int | Finds the customer, checks account limits and minimum opening balance, creates and stores a CurrentAccount. |
| `addAccount(Account a)` | private void | Adds an account to the account array. |
| `findAccount(int accNo)` | Account | Searches for an account using its account number. Returns null when not found. |
| `deposit(int accNo, double amt)` | int | Finds the account and delegates the deposit operation to it. |
| `withdraw(int accNo, double amt)` | int | Finds the account and delegates the withdrawal operation to it. |
| `transfer(int fromNo, int toNo, double amt)` | int | Finds both accounts and delegates the transfer operation to the source account. |
| `closeAccount(int accNo)` | int | Finds the account and requests it to close. |
| `countAccountsOf(int customerId)` | int | Counts how many accounts belong to a customer. |
| `getAccountsOf(int customerId)` | Account[] | Returns a new array containing the customer's accounts. |
| `applyMonthlyInterest()` | int | Finds active accounts that support interest, applies interest and returns the number of accounts credited. |
| `getTotalDeposits()` | double | Returns the sum of balances of all active accounts. |
| `displayAllAccounts()` | void | Displays all stored accounts. |
| `getLastCreatedAccount()` | Account | Returns the most recently created account. |
| `expandCustomers()` | private void | Creates a larger customer array and copies the existing customer references. |
| `expandAccounts()` | private void | Creates a larger account array and copies the existing account references. |

When either storage array becomes full, its capacity should be doubled and the existing elements should be copied into the new array.

---

### 5.12 BankApp – `app` package

**Purpose:** Provides the user interface for the application. This class contains the `main()` method, menu, input methods and display messages.

Create one Bank object and one Scanner object.

**Main menu**

```text
========== JAVA BANK ==========

1. Add Customer
2. Open Savings Account
3. Open Current Account
4. Deposit
5. Withdraw
6. Transfer
7. Show Mini Statement
8. Show All Accounts
9. Apply Monthly Interest
10. Close Account
0. Exit
```

**Input helper methods**

| Method | Return type | Responsibility |
|---|---|---|
| `readInt(Scanner sc, String prompt)` | int | Reads an integer. If the input is not an integer, displays a message and asks again. |
| `readDouble(Scanner sc, String prompt)` | double | Reads a decimal number. If the input is invalid, displays a message and asks again. |
| `readText(Scanner sc, String prompt)` | String | Displays a prompt and reads a line of text. |

**Menu responsibilities**

| Choice | What the application should do |
|---:|---|
| 1 | Read customer details, create Address and Customer objects, then register the customer with Bank. |
| 2 | Read customer ID and opening balance, then request a Savings Account. |
| 3 | Read customer ID and opening balance, then request a Current Account. |
| 4 | Read account number and amount, then deposit money. |
| 5 | Read account number and amount, then withdraw money. |
| 6 | Read source account, destination account and amount, then transfer money. |
| 7 | Read account number and display its latest five transactions as a mini statement. |
| 8 | Display all accounts. |
| 9 | Apply monthly interest and display how many accounts received interest. |
| 10 | Read account number and request account closure. |
| 0 | Display an exit message and terminate the menu loop. |

For operations that return a status code, display a suitable success message or the message returned by `Status.getMessage()`.

---

## 6. Global Project Rules

1. Use the package and class structure given in this document.
2. Keep all instance fields private unless a field is specifically required to be protected.
3. Access fields through constructors, getters and validated setters.
4. Store money values using `double`.
5. All transaction amounts must be greater than zero.
6. A phone number must contain exactly 10 digits.
7. A pincode must contain exactly 6 digits.
8. A customer name must contain only letters and spaces, with a length from 3 to 40 characters.
9. Email addresses must end with `@gmail.com` and contain at least one character before it.
10. A Savings Account must maintain a minimum balance of 1000.
11. A Current Account requires a minimum opening balance of 5000 and supports an overdraft limit of 5000.
12. A customer can have a maximum of 3 accounts.
13. A single deposit cannot exceed 100000.
14. A single Savings Account withdrawal cannot exceed 20000.
15. An account can be closed only when its balance is zero.
16. Keep the latest 50 transactions for each account.
17. Validate an operation before changing account data.
18. Keep user interaction and input reading in `BankApp`.
19. Use `Status` return codes to communicate the result of banking operations.
20. Use `LocalDateTime.now()` to record transaction date and time.

---

## 7. Step-by-Step Implementation Plan

Complete the project in the following order. Compile and test each class before moving to the next step.

| Step | Class / Interface | What to complete and test |
|---:|---|---|
| 1 | Create packages | Create `util`, `model` and `app` packages. |
| 2 | Status | Declare the status constants and implement `getMessage()`. Test every code. |
| 3 | Validator | Implement all validation methods. Test valid and invalid values. |
| 4 | Reportable | Declare statement methods and implement the default print method. |
| 5 | InterestBearing | Declare the two interest-related methods. |
| 6 | Address | Implement fields, constructor, getters, setters and `toString()`. |
| 7 | Customer | Implement fields, both constructors, validation, getters, setters, `equals()`, `hashCode()` and `toString()`. |
| 8 | Transaction | Implement constants, fields, constructor, getters, `typeName()` and `toString()`. |
| 9 | Account | Implement the abstract parent class, account operations, transaction history and statement generation. |
| 10 | SavingsAccount | Implement minimum balance, withdrawal limit and interest operations. |
| 11 | CurrentAccount | Implement overdraft-related methods. |
| 12 | Bank | Implement customer and account management, banking operations and storage expansion. |
| 13 | BankApp | Implement the menu, input helper methods and all menu operations. |
| 14 | Final testing | Execute the test checklist and correct any errors. |

### Suggested testing while developing

- After `Validator`, test every validation method independently.
- After `Customer`, create multiple customers and verify their IDs.
- After `Transaction`, create transactions and verify their generated IDs and timestamps.
- After `Account`, test deposit, withdrawal, transfer and closure.
- After each child account, test its specific balance rules.
- After `Bank`, register more than five customers and open more than five accounts to verify storage expansion.
- After `BankApp`, test every menu option from the console.

---

## 8. Test Checklist

Use the following cases to verify the completed application.

| # | Test case | Expected result |
|---:|---|---|
| 1 | Enter a phone number with fewer than 10 digits. | Phone validation fails. |
| 2 | Enter an email such as `abc@yahoo.com`. | Email validation fails. |
| 3 | Enter `rahul@gmail.com`. | Email validation succeeds. |
| 4 | Register two customers with the same phone number. | Second registration returns `DUPLICATE`. |
| 5 | Open Savings Account with 500. | Returns `BELOW_MIN_OPENING`. |
| 6 | Open Current Account with 3000. | Returns `BELOW_MIN_OPENING`. |
| 7 | Deposit -100. | Returns `INVALID_AMOUNT`. |
| 8 | Deposit 150000. | Returns `LIMIT_EXCEEDED`. |
| 9 | Savings balance is 5000; try to withdraw 4500. | Returns `INSUFFICIENT_FUNDS`. |
| 10 | Try to withdraw 25000 from a Savings Account. | Returns `LIMIT_EXCEEDED`. |
| 11 | Current balance is 5000; withdraw 9000. | Succeeds; balance becomes -4000. |
| 12 | Current balance is 5000; withdraw 11000. | Returns `INSUFFICIENT_FUNDS`. |
| 13 | Transfer money to the same account. | Returns `SAME_ACCOUNT`. |
| 14 | Transfer using an account number that does not exist. | Returns `ACCOUNT_NOT_FOUND`; balances remain unchanged. |
| 15 | Add 51 transactions to one account. | Only the latest 50 transactions are retained. |
| 16 | Register 6 customers. | Customer storage expands automatically. |
| 17 | Apply interest when Savings and Current Accounts exist. | Only active Savings Accounts receive interest. |
| 18 | Close an account that has a non-zero balance. | Returns `NON_ZERO_BALANCE`. |
| 19 | Try to open a fourth account for one customer. | Returns `LIMIT_EXCEEDED`. |
| 20 | Enter letters in an amount field. | The input method asks again without terminating the application. |
| 21 | Deposit into a closed account. | Returns `ACCOUNT_CLOSED`. |
| 22 | Close an account with a zero balance. | Returns `SUCCESS`; account becomes inactive. |

---

## 9. OOP Concept Verification Checklist

After completing the project, identify where each concept is implemented.

- [ ] Classes and objects
- [ ] Encapsulation through private fields and methods
- [ ] Constructor overloading
- [ ] Constructor chaining using `this()`
- [ ] Static variables and methods
- [ ] Final variables and final classes
- [ ] Inheritance using `extends`
- [ ] Parent constructor invocation using `super()`
- [ ] Method overloading
- [ ] Method overriding
- [ ] Abstract class and abstract methods
- [ ] Interface implementation
- [ ] Default interface method
- [ ] Runtime polymorphism
- [ ] `instanceof` and type casting
- [ ] Has-a relationships
- [ ] `toString()`
- [ ] `equals()` and `hashCode()`
- [ ] Packages and access modifiers

---

## 10. Viva and Discussion Questions

1. Why is `Account` designed as an abstract class?
2. Why do `SavingsAccount` and `CurrentAccount` extend `Account`?
3. What is the difference between method overloading and method overriding in this project?
4. Where is constructor chaining used?
5. Why does the Customer class have two constructors?
6. What is the purpose of the `super` keyword in the child account classes?
7. How does runtime polymorphism work when Bank stores accounts?
8. Why does `SavingsAccount` implement `InterestBearing`?
9. What is the purpose of the default method in `Reportable`?
10. Why are transaction fields not given setter methods?
11. Why should `equals()` and `hashCode()` be overridden together?
12. How does the application identify a Savings Account while applying interest?
13. How does the account transaction history retain only the latest 50 transactions?
14. What is the purpose of `static` ID counters?
15. Why should account balance be changed through deposit, withdrawal, transfer and interest operations instead of a direct setter?

---

## 11. Completion Criteria

Your project is considered complete when:

- All classes and interfaces are implemented in the correct packages.
- All menu options work as described.
- Customer and account details are stored and retrieved correctly.
- Deposit, withdrawal and transfer operations follow the defined rules.
- Savings and Current Accounts follow their respective balance rules.
- Transaction history and mini statements work correctly.
- Monthly interest is applied only to eligible active accounts.
- Account closure follows the zero-balance rule.
- All test cases have been executed successfully.
- You can explain the OOP concepts used in your implementation.
