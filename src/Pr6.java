import java.util.Scanner;

public class Pr6 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        int B = scanner.nextInt();
        boolean Result = (A%2!=0 && B%2==0) || (A%2==0 && B%2!=0);
        System.out.println("Result: "+Result);




    }
}
