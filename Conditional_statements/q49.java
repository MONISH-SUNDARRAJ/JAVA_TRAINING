import java.util.Scanner;
public class q49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int pin = 1234;
        int entered = sc.nextInt();

        if (entered == pin)
            System.out.println("PIN Matched. Access Granted");
        else
            System.out.println("Wrong PIN");
    }
}
