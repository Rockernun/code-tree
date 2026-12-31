import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {  // 각 행에 대해서
            // 대칭축 기준 왼편은 공백이 오른쪽에 있음
            for (int j = 0; j < N - i; j++) {
                System.out.print("*");
            }

            for (int j = N; j > N - i; j--) {
                System.out.print(" ");
            }

            // 대칭축 기준 오른편은 공백이 왼쪽에 있음
            for (int j = N; j > N - i; j--) {
                System.out.print(" ");
            }

            for (int j = 0; j < N - i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}