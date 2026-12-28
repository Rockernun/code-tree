import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        int num = A;

        while (true) {
            if (num > B) break;

            System.out.print(num + " ");
            
            if (num % 2 == 1) num *= 2;
            else if (num % 2 == 0) num += 3;
        }
    }
}