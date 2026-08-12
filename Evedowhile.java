package practice;
import java.util.Scanner;

public class Evedowhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the upper limit: ");
        int limit = scanner.nextInt();
        
        int i = 2;
        System.out.println("Even numbers up to " + limit + ":");
        do {
            if (i <= limit) {
                System.out.print(i + " ");
            }
            i += 2;
        } while (i <= limit);
        
        scanner.close();
    }
}
