import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        int D = sc.nextInt();
        int E = sc.nextInt();

        int r1 = (A > B) ? 1 : 0;
        int r2 = (A > C) ? 1 : 0;
        int r3 = (A > D) ? 1 : 0;
        int r4 = (A > E) ? 1 : 0;

        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
        System.out.println(r4);
    }
}