import java.util.Scanner;

public class Pr18 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int A = 15;
        int B = 17;
        int nA = ~A;
        int nB = ~B;
        System.out.println("~"+A+" = "+nA);
        System.out.println("~"+B+" = "+nB);
    }
}
