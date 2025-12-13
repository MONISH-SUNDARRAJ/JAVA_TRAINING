import java.util.Scanner;
public class q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a * b > 0)
            System.out.println("Product is Positive");
        else if (a * b < 0)
            System.out.println("Product is Negative");
        else
            System.out.println("Product is Zero");
    }
}
