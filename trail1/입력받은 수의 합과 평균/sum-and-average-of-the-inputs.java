import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int sum = 0;
        int count = 0;

        for (int i = 0; i < N; i++) {
            int input = sc.nextInt();

            sum += input;
        }

        System.out.print(sum + " ");
        System.out.printf("%.1f", (double) sum / N);
    }
}