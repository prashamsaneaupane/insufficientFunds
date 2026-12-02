public class Account {
private double balance;

public Account(double startingBalance) {
    balance = startingBalance;
}

  public void withdraw(double amount) throws InsufficientFundsException {
      if (amount > balance) {
          throw new InsufficientFundsException(
              "Insufficient funds: cannot withdraw $" + amount + " from balance of $" + balance);
      }
      balance -= amount;
  }
  public double getBalance() {
    return balance;
  }

}