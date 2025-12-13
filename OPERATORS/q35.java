import java.util.Scanner;
public class q35 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        final double pi=3.14;
        double r=sc.nextInt();
        double h=sc.nextInt();
        double area=2*pi*r*(r+h);
        double volume=pi*r*r*h;
        System.out.println("surface is:"+area);
        System.out.println(" volume is:"+volume);
        }
    }
