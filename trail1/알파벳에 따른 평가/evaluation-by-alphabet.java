import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String alpha = sc.next();
        if (alpha.equals("S")) System.out.println("Superior");
        else if (alpha.equals("A")) System.out.println("Excellent");
        else if (alpha.equals("B")) System.out.println("Good");
        else if (alpha.equals("C")) System.out.println("Usually");
        else if (alpha.equals("D")) System.out.println("Effort");
        else System.out.println("Failure");
    }
}