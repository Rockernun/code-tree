import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        int mul = 1;

        for (int i = 0; i < B; i++) {
            mul *= A;
        }

        System.out.print(mul);
    }
}