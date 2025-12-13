import java.util.Scanner;
public class q31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l1 = sc.nextInt();
        int l2 = sc.nextInt();
        int l3 = sc.nextInt();
        int l4 = sc.nextInt();

        if (l1 == l2 && l2 == l3 && l3 == l4)
            System.out.println("Square");
        else if (l1 == l3 && l2 == l4)
            System.out.println("Rectangle");
        else
            System.out.println("not a Square nor Rectangle");
    }
}
