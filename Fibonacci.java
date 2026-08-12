package practice;
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of terms (n): ");
        int n = scanner.nextInt();
     
        if (n <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
        } else {
            System.out.println("The first " + n + " Fibonacci numbers are:");
            
            int firstTerm = 0;
            int secondTerm = 1;
            
            for (int i = 1; i <= n; i++) {
                System.out.print(firstTerm + " ");
         
                int nextTerm = firstTerm + secondTerm;
             
                firstTerm = secondTerm;
                secondTerm = nextTerm;
            }
            System.out.println();
        }
    
        scanner.close();
    }
}
