import java.util.Scanner;

public class Pr14 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        if (A>=100 && A<=999) {
            int ones = A%10;
            int hundreds = A/100;
            boolean isPalindrome = ones==hundreds;
            System.out.println("Is Palindrome: " +isPalindrome );
        }else
            System.out.println("Is Not 3-digit Number!");
    }
}
