import java.util.Scanner;
public class SmartParkingfeecalc {
    static int calculateParkingFee(int hours) {
        int fee = 0;
        if (hours <= 2) {
            fee = hours * 20;
        } else if (hours <= 5) {
            fee = 2 * 20 + (hours - 2) * 15;
        } else {
            fee = 2 * 20 + 3 * 15 + (hours - 5) * 10;
        }
        return fee;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hours = sc.nextInt();
        System.out.println("Parking Fee: " + calculateParkingFee(hours));
    }
}
