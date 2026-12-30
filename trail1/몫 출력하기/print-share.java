import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = 0;

        while (true) {
            int input = sc.nextInt();

            if (input % 2 == 1) continue;
            else if (input % 2 == 0) {
                System.out.println(input / 2);
                count++;

                if (count == 3) break;
            }
        }
    }
}