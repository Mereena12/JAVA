package practice;
import java.util.Scanner;

public class FibonacciWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the maximum value limit for Fibonacci series: ");
        int max = scanner.nextInt();
        
        int first = 0, second = 1;
        System.out.println("Fibonacci series up to " + max + ":");
        
        while (first <= max) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
        
        scanner.close();
    }
}
