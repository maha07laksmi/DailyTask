import java.util.Scanner;
public class EmployeePerformance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();
        if (score < 0 || score > 100) {
            System.out.println("Invalid Score");
        }
        else if (score >= 90) {
            System.out.println("Excellent Performance");
        }
        else if (score >= 75) {
            System.out.println("Very Good Performance");
        }
        else if (score >= 50) {
            System.out.println("Good Performance");
        }
        else {
            System.out.println("Poor Performance");
        }
        sc.close();
    }
}
