package practice;
import java.util.Scanner;

public class VowelConsonant {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a single character: ");
       
        char ch = scanner.next().charAt(0);
    
        char lowerCh = Character.toLowerCase(ch);

        switch (lowerCh) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(ch + " is a vowel.");
                break;
                
            default:
               
                if (Character.isLetter(lowerCh)) {
                    System.out.println(ch + " is a consonant.");
                } else {
                    System.out.println("Error: '" + ch + "' is not a valid letter.");
                }
                break;
        }
        
        scanner.close();
    }
}
