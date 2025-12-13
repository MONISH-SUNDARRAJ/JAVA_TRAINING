import java.util.Scanner;
public class q34 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        final double pi=3.14;
        double l=sc.nextInt();
        double surface=4*pi*l*l;
        double volume=(4/3)*pi*l*l*l;
        System.out.println("surface is:"+surface);
        System.out.println(" volume is:"+volume);
        }
    }
