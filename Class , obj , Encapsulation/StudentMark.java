import java.util.Scanner;
class Student {
    private int roll;
    private String name;
    private int marks;
    void setDetails(int roll, String name, int marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }
    void display() {
        System.out.println("Roll Number: " + roll);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks");
        }
        else if (marks >= 90) {
            System.out.println("Grade: A");
        }
        else if (marks >= 75) {
            System.out.println("Grade: B");
        }
        else if (marks >= 60) {
            System.out.println("Grade: C");
        }
        else {
            System.out.println("Grade: Fail");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int roll = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int marks = sc.nextInt();
        Student s = new Student();
        s.setDetails(roll, name, marks);
        s.display();
        sc.close();
    }
}
