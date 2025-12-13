import java.util.Scanner;
public class q24 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        final double phi=3.14;
        System.out.print("enter radius: ");
        double radius=sc.nextDouble();
        double area=phi*radius*radius;
        System.out.print(area);
    }
}
