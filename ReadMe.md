# Homework — Insufficient Funds Exception

## Overview

Create a Java program made of three files: a custom checked exception class, an `Account` class that throws it, and a driver class that catches it. This assignment covers writing your own exception type by extending `Exception`.

**Files:** `InsufficientFundsException.java`, `Account.java`, `AccountDemo.java`

---

## Requirements

### `InsufficientFundsException.java`

- A custom **checked** exception that extends `Exception`:
  ```java
  public class InsufficientFundsException extends Exception {
      public InsufficientFundsException(String message) {
          super(message);
      }
  }
  ```

### `Account.java`

- One private field: `private double balance;`
- A constructor: `public Account(double startingBalance)`
- A `withdraw` method that **declares** the checked exception and **throws** it when the withdrawal is too large:
  ```java
  public void withdraw(double amount) throws InsufficientFundsException {
      if (amount > balance) {
          throw new InsufficientFundsException(
              "Insufficient funds: cannot withdraw $" + amount + " from balance of $" + balance);
      }
      balance -= amount;
  }
  ```
- A getter: `public double getBalance()`

### `AccountDemo.java`

- Contains `public static void main(String[] args)`.
- Uses `Scanner` to read a starting balance and a withdrawal amount — nothing should be hard-coded.
- Creates an `Account` object with the starting balance.
- Calls `withdraw` inside a `try` block, catching `InsufficientFundsException`:
  ```java
  try {
      account.withdraw(amount);
      System.out.println("Withdrawal successful.");
  } catch (InsufficientFundsException e) {
      System.out.println(e.getMessage());
  } finally {
      System.out.printf("Current Balance: $%.2f%n", account.getBalance());
  }
  ```

---

## Sample Runs

**Successful withdrawal:**
```text
Account Setup
---------------
Enter starting balance: 500.00
Enter withdrawal amount: 200.00
Withdrawal successful.
Current Balance: $300.00
```

**Insufficient funds:**
```text
Account Setup
---------------
Enter starting balance: 100.00
Enter withdrawal amount: 250.00
Insufficient funds: cannot withdraw $250.0 from balance of $100.0
Current Balance: $100.00
```

---

## Restrictions

- `withdraw` must declare `throws InsufficientFundsException` and actually `throw` it — do not just return an error code or `boolean`.
- `Account` must not contain a `main` method — all logic runs through `AccountDemo`.
- `balance` must be `private`; it may only change inside `withdraw`.
- The `finally` block must be used to print the current balance, so it displays whether or not the withdrawal succeeded.
- No values may be hard-coded — all must come from `Scanner` input.

---

## Compile & Run

```bash
javac AccountDemo.java
java AccountDemo
```

---

## Submission
After writing AND testing your codes, make sure that these 3 files are in the 
insufficientFunds folder: `InsufficientFundsException.java`, `Account.java`, and `AccountDemo.java`.  

Zip up the insufficientFunds folder.  I do not want a folder inside a folder or some other funky folder hierarchy structure. The folder you're zipping up is simply the insufficientFunds folder.  When you zip it up you should get insufficientFunds.zip, not `insufficientFunds (1).zip` or `insufficientFunds 2.zip` or some other variations of that. 
Hint:
- if you go to a terminal you can type `zip -l insufficientFunds.zip` to see the contents of the zip file after you must have created it.
- if you're using gradle, maven or any other build tool, it is your responsibility to ensure the folder structure I'm asking for.


