import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int B = sc.nextInt();
        int A = sc.nextInt();

        while (A <= B) {
            if (B % 2 == 0) System.out.print(B + " ");
            B--;
        }
    }
}