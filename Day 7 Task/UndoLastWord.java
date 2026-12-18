import java.util.Scanner;
class UndoLastWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().trim();
        int pos = str.lastIndexOf(" ");
        if (pos != -1) {
            str = str.substring(0, pos);
        } else {
            str = "";
        }
        System.out.println("Output: " + str);
        sc.close();
    }
}