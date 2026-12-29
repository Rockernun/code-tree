import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int count = 0;

        for (int i = 1; i <= N; i++) {
            if (isYear(i)) count++;
        }

        System.out.print(count);
    }

    private static boolean isYear(int n) {
        boolean result = false;

        if (n % 100 == 0 && n % 400 != 0) return result;
        if (n % 4 == 0) result = true;
        
        return result;
    }
}