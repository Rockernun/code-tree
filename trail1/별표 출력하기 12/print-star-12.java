import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int row = 1; row <= N; row++) {
            for (int col = 1; col <= N; col++) {
                if (row == 1) {
                    System.out.print("* ");
                } else if (row > 1 && col % 2 == 1) {
                    System.out.print("  ");
                } else if (row > 1 && col % 2 == 0) {
                    if (row > col) {
                        System.out.print("  ");
                        continue;
                    }
                    System.out.print("* ");
                }
            }

            System.out.println();
        }
    }
}