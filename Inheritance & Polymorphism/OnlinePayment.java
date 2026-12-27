import java.util.Scanner;
class Payment {
    double processPayment(double amount) {
        return 0;
    }
}
class UPIPayment extends Payment {
    double processPayment(double amount) {
        return amount * 1 / 100;
    }
}
class CardPayment extends Payment {
    double processPayment(double amount) {
        return amount * 2 / 100;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine();
        double amount = sc.nextDouble();
        Payment p;
        if (type.equalsIgnoreCase("UPI")) {
            p = new UPIPayment();
        }
        else {
            p = new CardPayment();
        }
        double charge = p.processPayment(amount);
        System.out.println("Payment Method: " + type);
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + (amount + charge));
        sc.close();
    }
}
