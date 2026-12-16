import java.util.Scanner;
public class NumberAnalysis {
    static int factorial(int n) {
        if (n == 0)
            return 1;
        return n * factorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int digitsum = 0;
        int reverse = 0;
        int primecount = 0;
        int temp = n;
        int count = 0;
        while (temp > 0) {
            int digit = temp % 10;
            digitsum = digitsum + digit;
            sum = sum + (int)Math.pow(digit, 3);
            reverse = reverse * 10 + digit;
            count++;
            temp = temp / 10;
        }
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                primecount++;
            }
        }
        System.out.println("===== NUMBER ANALYSIS =====");
        System.out.println("Original Number: " + n);
        System.out.println("Sum of Digits: " + digitsum);
        System.out.println("Reverse Number: " + reverse);
        System.out.println("Digit Count: " + count);
        if (n == reverse) {
            System.out.println("Palindrome: Yes");
        } else {
            System.out.println("Palindrome: No");
        }
        if (n == sum) {
            System.out.println("Armstrong: Yes");
        } else {
            System.out.println("Armstrong: No");
        }
        if (n > 1 && primecount == 2) {
            System.out.println("Prime: Yes");
        } else {
            System.out.println("Prime: No");
        }
        System.out.println("Factorial of Digit Sum: " + factorial(digitsum));

    }
}