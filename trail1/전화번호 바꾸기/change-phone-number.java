import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String phone = sc.next();
        String[] split = phone.split("-");
        System.out.println(split[0] + "-" + split[2] + "-" + split[1]);
    }
}