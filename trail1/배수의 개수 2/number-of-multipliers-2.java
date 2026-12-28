import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = 0;

        for (int i = 0; i < 10; i++) {
            int input = sc.nextInt();

            if (input % 2 == 1) count++;
        }

        System.out.println(count);
    }
}