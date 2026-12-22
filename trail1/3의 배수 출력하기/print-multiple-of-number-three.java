import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int num = 1;

        while (num <= N) {
            if (num % 3 == 0) System.out.print(num + " ");
            num++;
        }
    }
}