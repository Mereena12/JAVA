package practice;
import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        int originalNumber = scanner.nextInt();
        
        int tempNumber = originalNumber;
        int reversedNumber = 0;
        
        while (tempNumber > 0) {
            int lastDigit = tempNumber % 10;
            reversedNumber = (reversedNumber * 10) + lastDigit;
            tempNumber = tempNumber / 10;
        }

        if (originalNumber == reversedNumber) {
            System.out.println(originalNumber + " is a palindrome.");
        } else {
            System.out.println(originalNumber + " is not a palindrome.");
        }

        scanner.close();
    }
}
