# Digital Bank System

## Problem Description

A rising digital bank needs a software system to manage its customers' accounts. The system must be able to create different types of accounts, process basic financial transactions (deposit, withdrawal, transfer), and calculate specific taxes/tributes.

To model this system, fundamental Object-Oriented Programming concepts will be applied. The core idea is to create a flexible structure that allows the bank, in the future, to add new account types (such as Salary Account or Investment Account) with minimal changes to the existing code.

To achieve this, we will use **Inheritance** to model account types, **Interfaces** to define behavior contracts (such as being taxable), and **Polymorphism** to handle different accounts in a unified way.

---

## Functional Requirements

The system shall run via console and present a main menu with the following options:

### 1. Create Account
- The system must ask for the customer's name.
- The user must choose the type of account to be created: **Checking Account** or **Savings Account**.
- An account number must be automatically generated sequentially (101, 102, 103, ...).
- The created account must be stored in an account list.

### 2. Make a Deposit
- Request the account number and the amount to be deposited.
- Find the account in the list and add the amount to the balance. Display a success message.

### 3. Make a Withdrawal
- Request the account number and the amount to be withdrawn.
- Check if there is sufficient balance.
    - For **Checking Account**, the withdrawal has a **5% fee** on the withdrawn amount. The final balance cannot be negative.
    - For **Savings Account**, the withdrawal has **no fee**.
- If the withdrawal is possible, decrement the value from the balance. Otherwise, display an insufficient balance message.

### 4. Make a Transfer
- Request the source account number, the destination account number, and the amount.
- Apply the same withdrawal logic and fee to the source account and, if the operation is successful, deposit the amount into the destination account.

### 5. List Accounts
- Display a list of all registered accounts.
- For each account, show: **Number**, **Customer Name**, **Balance**, and **Account Type** (Checking or Savings).

### 6. Calculate Total Taxes/Tributes
- The system must iterate through all accounts and calculate the total amount of taxes to be collected.
- Only the **Checking Account** is taxable. The tax corresponds to **1% of the account's current balance**.
- At the end, display the consolidated total tax amount.

### 7. Exit
- Terminates the program execution.

---

## Mandatory Technical Requirements

For the implementation, you must use the following concepts:

- **Language:** Java

- **Object-Oriented Programming:**
    - **Abstract Class (`Conta`):** Create an abstract base class `Conta` with attributes and methods common to all accounts (e.g., `numero`, `cliente`, `saldo`, `depositar()`, `sacar()`, `transferir()`). The withdrawal and transfer methods must be abstract to force implementation in the child classes.
    - **Inheritance:** Create the classes `ContaCorrente` (Checking Account) and `ContaPoupanca` (Savings Account) that inherit from the `Conta` class.
    - **Polymorphism:** Use a single list (`ArrayList<Conta>`) to store objects of both `ContaCorrente` and `ContaPoupanca`. Method calls (such as `sacar()`) must behave differently depending on the actual type of the object in the list.
    - **Interface (`ITributavel`):** Create an interface called `ITributavel` containing a method `calculaTributos()`. The `ContaCorrente` class must implement this interface.

- **Data Structure:** Use `ArrayList` to store the account list.

- **Control Flow:** The main menu must be implemented with `switch-case` and a `while` loop.

- **User Interface:** User interaction must be done via console (`Scanner`).

---

## Submission Instructions

1. Create a new repository on GitHub to develop the activity. Maintain a good commit history.
2. For submission, submit your GitHub repository link or a `.zip` file containing the project's `.java` files.

---

## Professor's Hint

For the **"Calculate Total Taxes"** functionality, you will need to iterate through the account list and check which accounts are taxable. The `instanceof` operator is perfect for this! It allows you to check if an object is an instance of a certain class or if it implements an interface.

Here is an example of how you can structure this logic:

```java
// Assuming you have an account list: ArrayList<Conta> listaDeContas;

double totalTributos = 0.0;

// Iterate through the list polymorphically
for (Conta conta : listaDeContas) {
    // Check if the current account implements the ITributavel interface
    if (conta instanceof ITributavel) {
        // If so, cast it to call the interface method
        ITributavel contaTributavel = (ITributavel) conta;
        totalTributos += contaTributavel.calculaTributos();
    }
}

System.out.println("\n========================================");
System.out.println("Total taxes to collect: R$ " + totalTributos);
System.out.println("========================================");