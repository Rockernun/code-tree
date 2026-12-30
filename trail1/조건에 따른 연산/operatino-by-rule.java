import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int count = 0;

        while (true) {

            if (N >= 1000) {
                System.out.println(count);
                break;
            }

            if (N % 2 == 0) {
                N = N * 3 + 1;
            } else {
                N = N * 2 + 2;
            }

            count++;
        }
    }
}