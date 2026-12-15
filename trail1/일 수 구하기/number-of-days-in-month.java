import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int Y = sc.nextInt();

        if (Y == 1 || Y == 3 || Y == 5 || Y == 7 || Y == 8 || Y == 10 || Y == 12) {
            System.out.println(31);
        } else if (Y == 4 || Y == 6 || Y == 9 || Y == 11) {
            System.out.println(30);
        } else {
            System.out.println(28);
        }
    }
}