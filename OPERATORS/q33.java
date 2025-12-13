import java.util.Scanner;
public class q33 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int b=sc.nextInt();
        int h=sc.nextInt();
        int surface=2*(l*b+b*h+h*l);
        int volume=l*b*h;
        System.out.println("surface is:"+surface);
        System.out.println(" volume is:"+volume);
            
        }
    }
