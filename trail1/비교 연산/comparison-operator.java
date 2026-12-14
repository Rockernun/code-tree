import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        int r1 = (A >= B) ? 1 : 0;
        int r2 = (A > B) ? 1 : 0;
        int r3 = (B >= A) ? 1 : 0;
        int r4 = (B > A) ? 1 : 0;
        int r5 = (A == B) ? 1 : 0;
        int r6 = (A != B) ? 1 : 0;

        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
        System.out.println(r4);
        System.out.println(r5);
        System.out.println(r6);
    }
}