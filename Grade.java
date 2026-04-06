import java.util.Scanner;
public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        int grade = marks / 10; 
        switch (grade) {
            case 1:
                System.out.println("Grade: A+");
                break;
            case 2:
                System.out.println("Grade: A");
                break;
            case 3:
                System.out.println("Grade: B");
                break;
            case 4:
                System.out.println("Grade: C");
                break;
            default:
                System.out.println("Grade: U");
        }
    }
}