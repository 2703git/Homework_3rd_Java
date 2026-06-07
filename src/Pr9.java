import java.util.Scanner;

public class Pr9 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        int B = scanner.nextInt();
        int C = scanner.nextInt();
        boolean Result = A>0 || B>0 || C>0;
        System.out.println("Result: "+Result);

    }
}
