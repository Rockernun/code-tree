import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        int person = 0;

        while (true) {
            int input = sc.nextInt();

            if (input > 29 || input < 20) break;
            sum += input;
            person++;
        }

        System.out.printf("%.2f", (double) sum / person);
    }
}