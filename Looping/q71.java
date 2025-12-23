import java.util.Scanner;
public class q71 {
    static int digitSum(int n) {
        int s = 0;
        while (n > 0) {
            s += n % 10;
            n /= 10;
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            int t = i;
            while (t > 9) {
                t = digitSum(t);
            }
            if (t == 1)
                System.out.print(i + " ");
        }
    }
}
