package practice;
import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int num = scanner.nextInt();
        long factorial = 1;
        int i = num;
        while (i > 1) {
            factorial *= i;
            i--;
        }
        System.out.println("Factorial of " + num + " is: " + factorial);
        scanner.close();
    }
}
