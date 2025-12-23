import java.util.Scanner;
public class q65 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            int temp = i, sum = 0, digits = 0;

            int t = i;
            while (t > 0) {
                digits++;
                t /= 10;
            }

            t = i;
            while (t > 0) {
                int d = t % 10;
                sum += Math.pow(d, digits);
                t /= 10;
            }

            if (sum == i)
                System.out.print(i + " ");
        }
    }
}
