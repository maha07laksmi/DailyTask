import java.util.Scanner;
public class DiscountCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        boolean premium = sc.nextBoolean();
        int discount = 0;
        if (amount >= 10000) {
            discount = 30;
        } else if (amount >= 5000) {
            discount = 20;
        } else if (amount >= 1000) {
            discount = 10;
        }
        double finalAmount = amount - (amount * discount / 100);
        if (premium) {
            finalAmount = finalAmount - (finalAmount * 5 / 100);
        }
        System.out.println("Purchase Amount: " + amount);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Final Amount: " + (int)finalAmount);
        sc.close();
    }
}
