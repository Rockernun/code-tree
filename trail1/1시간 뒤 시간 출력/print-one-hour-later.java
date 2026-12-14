import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String time = sc.next();
        String[] split = time.split(":");
        System.out.println(Integer.parseInt(split[0]) + 1 + ":" + split[1]);
    }
}