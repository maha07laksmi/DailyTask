import java.util.Scanner;
class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Sentence 1: ");
        String s1 = sc.nextLine().toLowerCase().replace(" ", "");
        System.out.print("Enter Sentence 2: ");
        String s2 = sc.nextLine().toLowerCase().replace(" ", "");
        if (s1.length() != s2.length()) {
            System.out.println("Not Anagrams");
        } 
        else {
            for (int i = 0; i < s1.length(); i++) {
                char ch = s1.charAt(i);
                if (s2.indexOf(ch) != -1) {
                    s2 = s2.replaceFirst("" + ch, "");
                }
            }
            if (s2.length() == 0) {
                System.out.println("Both sentences are Anagrams");
            } else {
                System.out.println("Not Anagrams");
            }
        }
        sc.close();
    }
}