import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int odd = 1, even = n;

        for(int i = 0; i < 2 * n; i++){
            if(i % 2 == 0){
                for(int j = 0; j < even; j++)
                    System.out.print("* ");

                even--;
            }
            else{
                for(int j = 0; j < odd; j++)
                    System.out.print("* ");

                odd++;
            }

            System.out.println();
        }
    }
}
