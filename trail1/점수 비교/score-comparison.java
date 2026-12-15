import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int mathA = sc.nextInt();
        int engA = sc.nextInt();

        int mathB = sc.nextInt();
        int engB = sc.nextInt();

        int result = (mathA > mathB && engA > engB) ? 1 : 0;
        System.out.println(result);
    }
}