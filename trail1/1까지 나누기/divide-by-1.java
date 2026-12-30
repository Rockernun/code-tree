import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int count = 0;

        int number = 1;

        while (true) {
            if (N <= 1) {
                System.out.print(count);
                break;
            }

            N /= number;
            count++;
            number++;
        }
    }
}