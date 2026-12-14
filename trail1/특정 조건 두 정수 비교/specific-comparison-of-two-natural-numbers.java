import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        int result1 = (A < B) ? 1 : 0;
        int result2 = (A == B) ? 1 : 0;

        System.out.println(result1 + " " + result2);
    }
}