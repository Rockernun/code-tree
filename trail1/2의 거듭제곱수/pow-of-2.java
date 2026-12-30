import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int count = 0;

        while (true) {
            if (N == 1) break;
            N /= 2;
            count++;
        }

        System.out.print(count);
    }
}