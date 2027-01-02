import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = N; i >= 1; i--) {  // 행
            for (int j = N; j >= 1; j--) {  // 열
                System.out.print("(" + i + "," + j + ") ");
            }

            System.out.println();
        }
    }
}