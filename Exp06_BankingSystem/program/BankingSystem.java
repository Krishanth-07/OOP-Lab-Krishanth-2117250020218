import java.util.Scanner;

interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    void showBalance();
}

class SavingsAccount implements Account {
    private double balance;

    SavingsAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            balance += amount;
            System.out.println("Deposit successful, Balance = " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful, Balance = " + balance);
        }
    }

    public void showBalance() {
        System.out.println("Current Balance = " + balance);
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Account Holder: Krishanth | Account No: 2117250020218");
        System.out.print("Enter initial balance: ");
        Account acc = new SavingsAccount(sc.nextDouble());
        int choice;

        do {
            System.out.println("1.Deposit 2.Withdraw 3.Show Balance 4.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Amount: ");
                    acc.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Amount: ");
                    acc.withdraw(sc.nextDouble());
                    break;
                case 3:
                    acc.showBalance();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
