import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        for (int i = a; i <= b; i++) {
            if (i % c == 0) {
                System.out.print("NO");
                return;
            }
        }

        System.out.print("YES");
    }
} 