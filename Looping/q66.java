import java.util.Scanner;
public class q66 {
    static int fact(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++)
            f *= i;
        return f;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            int temp = i, sum = 0;

            while (temp > 0) {
                int d = temp % 10;
                sum += fact(d);
                temp /= 10;
            }

            if (sum == i)
                System.out.print(i + " ");
        }
    }
}
