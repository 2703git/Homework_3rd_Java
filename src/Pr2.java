import java.util.Scanner;

public class Pr2 {
    public static void main(String[] args){
        Scanner scanner =  new Scanner(System.in);
        int A = scanner.nextInt();
        int B = scanner.nextInt();
        boolean result = A>2 && B<=3;
        System.out.println("result: "+result);
    }
}
