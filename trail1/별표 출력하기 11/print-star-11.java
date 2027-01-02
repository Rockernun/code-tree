import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = 1; i <= 2 * N + 1; i++) {
            for (int j = 1; j <= 2 * N + 1; j++) {
                // 짝수 행 & 짝수 열인 곳은 공백
                if (i % 2 == 0 && j % 2 == 0) {
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }

            System.out.println();
        }
    }
}