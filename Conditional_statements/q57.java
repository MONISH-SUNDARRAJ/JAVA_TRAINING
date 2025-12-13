import java.util.Scanner;
public class q57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long mobile = sc.nextLong();

        if (mobile >= 1000000000L && mobile <= 9999999999L)
            System.out.println("Valid Number");
        else
            System.out.println("Invalid Number");
    }
}
