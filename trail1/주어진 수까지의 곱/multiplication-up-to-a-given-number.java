import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        int mul = 1;

        for (int i = A; i <= B; i++) {
            mul *= i;
        }

        System.out.print(mul);
    }
}