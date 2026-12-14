import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String number = sc.next();
        String[] split = number.split("-");
        System.out.println(split[0] + split[1]);
    }
}