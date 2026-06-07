import java.util.Scanner;

public class Pr13 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        if (A>=100 && A<=999) {
            int ones = A%10;
            int tens = (A/10)%10;
            int hundreds = A/100;
            int NewA = tens * 100 + hundreds * 10 + ones;
            System.out.println("New Number: " + NewA);
        }else
            System.out.println("Is Not 3-digit Number!");
    }
}
