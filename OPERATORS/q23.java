import java.util.Scanner;
public class q23 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter base: ");
        Double base=sc.nextDouble();
        System.out.print("enter height: ");
        Double height=sc.nextDouble();
        Double area=0.5*base*height;
        System.out.print(area);
    }
}
