import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            if (i % 3 == 0 || contains369(i)) {
                System.out.print(0 + " ");
            } else {
                System.out.print(i + " ");
            }
        }
    }

    private static boolean contains369(int number) {
        String numIntoStr = String.valueOf(number);
        boolean result = false;

        if (numIntoStr.length() == 1) {
            char c = numIntoStr.charAt(0);
            if (c == '3' || c == '6' || c == '9') result = true;
        } else if (numIntoStr.length() == 2) {
            char c1 = numIntoStr.charAt(0);
            char c2 = numIntoStr.charAt(1);

            if (c1 == '3' || c1 == '6' || c1 == '9') result = true;
            if (c2 == '3' || c2 == '6' || c2 == '9') result = true;
        }

        return result;
    }
}