import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = 1; i <= N * 2; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < N - (i - 1) / 2; j++) {
                    System.out.print("* ");
                }
            } else {
                for (int j = 0; j < 1 + (i / 2); j++) {
                    System.out.print("* ");
                }
            }

            System.out.println();
        }
    }
}