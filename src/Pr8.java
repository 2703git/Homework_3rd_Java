import java.util.Scanner;

public class Pr8 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        int ones = A%10;
        int tens = (A%100)/10;
        System.out.println("ones: "+ones+"\ntens: "+tens);

    }
}
