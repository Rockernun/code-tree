import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a1 = sc.next();
        int b1 = sc.nextInt();

        String a2 = sc.next();
        int b2 = sc.nextInt();

        String a3 = sc.next();
        int b3 = sc.nextInt();

        int result = 0;

        if (a1.equals("Y") && b1 >= 37) result++;
        if (a2.equals("Y") && b2 >= 37) result++;
        if (a3.equals("Y") && b3 >= 37) result++;

        if (result >= 2) System.out.println("E");
        else System.out.println("N");
    }
}