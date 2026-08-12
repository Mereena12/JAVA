package practice;
import java.util.Scanner;

public class DigitSum{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
  
        System.out.print("Enter a four-digit number: ");
        int number = scanner.nextInt();

        int originalNumber = number;
        int sum = 0;

        while (number != 0) {
        int digit = number % 10;  
            sum += digit;           
            number /= 10;
        }
 
        System.out.println("The sum of the digits of " + originalNumber + " is: " + sum);
  
        scanner.close();
    }
}
