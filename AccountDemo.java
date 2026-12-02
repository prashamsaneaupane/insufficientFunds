import java.util.Scanner;

public class AccountDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Account Setup");
        System.out.println("---------------");

        System.out.print("Enter starting balance: ");
        double startingBalance = input.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        double amount = input.nextDouble();

        Account account = new Account(startingBalance);

  try {
      account.withdraw(amount);
      System.out.println("Withdrawal successful.");
  } catch (InsufficientFundsException e) {
      System.out.println(e.getMessage());
  } finally {
      System.out.printf("Current Balance: $%.2f%n", account.getBalance());
  }
  
  input.close();
}

}
