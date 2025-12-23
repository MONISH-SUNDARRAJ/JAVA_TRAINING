import java.util.Scanner;
public class q17 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0,div=0;
        int temp=n;
        while(temp>0){
            int dig=temp%10;
            div+=dig;
            temp/=10;
        }
        System.out.print((div%n==0)?"it is harshad":"not harshad");
    }
}