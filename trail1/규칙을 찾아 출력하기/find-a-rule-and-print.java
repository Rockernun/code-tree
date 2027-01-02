import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        if (N == 1) {
            System.out.print("*");
        } else if (N == 2) {
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print("* ");
                }

                System.out.println();
            }
        }

        if (N >= 3) {
            // 양끝이 아닌 x번째 열은 1 ~ x번째까지 행에 공백을 출력
            for (int i = 1; i <= N; i++) {  // 행
                for (int j = 1; j <= N; j++) {  // 열
                    if (j != 1 && j != N) {  // 양끝이 아닌 열들
                        if (i >= 2 && i <= j) {
                            System.out.print("  ");
                        } else {
                            System.out.print("* ");
                        }
                    } else {
                        System.out.print("* ");
                    }
                }

                System.out.println();
            }
        }
    }
}