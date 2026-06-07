import java.util.Scanner;

public class Pr12 {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        int A = scanner.nextInt();
        int ones = A%10;
        int tens = (A/10)%10;
        int hundreds = A/100;
        boolean increasing = tens==hundreds+1 && ones==tens+1;
        boolean decreasing = tens==ones+1 && hundreds==tens+1;
        boolean inOrder = increasing || decreasing;
        boolean threeDigit = A>=100 && A<=999;
        boolean Result = threeDigit && inOrder;
        System.out.println("Result: "+Result);
    }
}
