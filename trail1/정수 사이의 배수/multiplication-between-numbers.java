import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        int sum = 0;
        int count = 0;

        for (int i = A; i <= B; i++) {
            if (i % 5 == 0 || i % 7 == 0) {
                sum += i;
                count++;
            }
        }

        System.out.print(sum + " ");
        System.out.printf("%.1f", (double) sum / count);
    }
}