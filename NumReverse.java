package practice;
import java.util.Scanner;

public class NumReverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer to reverse: ");
        int num = scanner.nextInt();
        
        int reversed = 0;
        for (; num != 0; num /= 10) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
        }
        System.out.println("Reversed number: " + reversed);
        scanner.close();
    }
}
