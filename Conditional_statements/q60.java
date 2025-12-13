import java.util.Scanner;
public class q60 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int usage = sc.nextInt();

        if (usage < 40)
            System.out.println("Low Data");
        else if (usage <= 80)
            System.out.println("Half Consumed");
        else
            System.out.println("Data Over");
    }
}


