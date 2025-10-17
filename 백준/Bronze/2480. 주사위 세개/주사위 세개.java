import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // DO Somethimg
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int[] dice = {a, b, c};
        int max = 0;
        int[] count = {0, 0, 0, 0, 0, 0};

        for (int i = 0; i < 3; i ++) {
            try {
                count[dice[i] - 1] ++;
                if (dice[i] > max) {
                    max = dice[i];
                }
            } catch (NumberFormatException e) {
                System.out.println(e);
                return;
            }
        }

        for (int i = 0; i < 6; i ++) {
            if (count[i] == 3) {
                System.out.println(10000 + (i + 1) * 1000);
                return;
            } else if (count[i] == 2) {
                System.out.println(1000 + (i + 1) * 100);
                return;
            }
        }

        System.out.println(max * 100);
        return;
    }
}
