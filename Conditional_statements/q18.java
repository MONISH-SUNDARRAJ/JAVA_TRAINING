import java.util.Scanner;
public class q18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n >= 0 && n <= 9)
            System.out.println("Single-digit");
        else if (n >= 10 && n <= 99)
            System.out.println("Two-digit");
        else if (n >= 100 && n <= 999)
            System.out.println("Three-digit");
        else
            System.out.println("More than three digits");
    }
}
