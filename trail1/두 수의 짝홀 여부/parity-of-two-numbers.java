import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        String result1 = (a % 2 == 0) ? "even" : "odd";
        String result2 = (b % 2 == 0) ? "even": "odd";

        System.out.println(result1);
        System.out.println(result2);
    }
}