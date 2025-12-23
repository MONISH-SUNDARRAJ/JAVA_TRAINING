import java.util.Scanner;
public class q8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int lcm=0;
        int a=sc.nextInt();
        int b=sc.nextInt();
        int x=a;
        int y=b;
        while(b>0){
            int rem=a%b;
            a=b;
            b=rem;
        }

        lcm=x*y/a;
        System.out.print(lcm);
    }
}