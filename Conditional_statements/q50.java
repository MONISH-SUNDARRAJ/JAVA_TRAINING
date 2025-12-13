import java.util.Scanner;
public class q50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 5000;
        int amount = sc.nextInt();

        if (amount <= balance && amount % 100 == 0)
            System.out.println("Withdrawal Successful");
        else
            System.out.println("Invalid Withdrawal");
    }
}
