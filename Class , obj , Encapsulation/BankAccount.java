import java.util.Scanner;
class BankAccount {
    private int accountNumber;
    private String holderName;
    private double balance;
    BankAccount(int acc, String name, double balance) {
        this.accountNumber = acc;
        this.holderName = name;
        this.balance = balance;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Successful");
        }
        else {
            System.out.println("Invalid Amount");
        }
    }
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + holderName);
        System.out.println("Final Balance: " + (int)balance);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int acc = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double balance = sc.nextDouble();
        double deposit = sc.nextDouble();
        double withdraw = sc.nextDouble();
        BankAccount b = new BankAccount(acc, name, balance);
        b.deposit(deposit);
        b.withdraw(withdraw);
        b.display();
        sc.close();
    }
}
