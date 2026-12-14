import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String date = sc.next();
        String[] split = date.split("-");
        System.out.println(split[2] + "." + split[0] + "." + split[1]);
    }
}