import java.util.Scanner;

public class Pr10 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        boolean Result = A>=10 && A<=99 && A%2==0;
        System.out.println("Result: "+Result);

    }
}
