import java.util.Scanner;
public class q42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bill = sc.nextInt();
        double discount;

        if (bill >= 5000)
            discount = bill * 0.20;
        else if (bill >= 2000)
            discount = bill * 0.10;
        else
            discount = bill * 0.05;

        System.out.println("Discount = " + discount);
        System.out.println("Final Amount = " + (bill - discount));
    }
}
