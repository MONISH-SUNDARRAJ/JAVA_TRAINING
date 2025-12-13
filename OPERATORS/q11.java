import java.util.Scanner;
public class q11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int l=a%10;  //123=3
        int f=a/100; //123=1
        int m=(a/10)%10;
        System.out.print(m);
    }
    
}
