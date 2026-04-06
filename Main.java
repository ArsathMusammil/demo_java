import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n = sc.nextDouble();
        if (n > 0 && n <= 100) {
            System.out.print("0");
        } 
        else if (n > 100 && n <= 200) {
            double f = n * 0.8;
            System.out.print(f);
        } 
        else if (n > 200 && n <= 300) {
            double m = n * 0.15;
            System.out.print(m);
        } 
        else if (n > 300) {
            double t = n * 0.3;
            System.out.print(t);
        } 
        else {
            System.out.print("Invalid Input");
        }
    }
}