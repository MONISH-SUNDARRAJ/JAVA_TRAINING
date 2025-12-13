import java.util.Scanner;
public class q55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age < 12)
            System.out.println("Child Ticket is 25");
        else if (age < 60)
            System.out.println("Adult Ticket is 50");
        else
            System.out.println("Senior Citizen Ticket is 75");
    }
}
