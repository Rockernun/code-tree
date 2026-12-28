import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {
            int input = sc.nextInt();

            if (input % 2 == 1 && input % 3 == 0) {
                System.out.println(input);
            }
        }     
    }
}