import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int b100 = b / 100;
        int b10 = b % 100 / 10;
        int b1 = b % 100 % 10;

        int result3 = a * b1;
        int result4 = a * b10;
        int result5 = a * b100;

        int result6 = result3 + (result4 * 10) + (result5 * 100);

        System.out.println(result3);
        System.out.println(result4);
        System.out.println(result5);
        System.out.println(result6);
    }
}
