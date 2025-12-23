import java.util.Scanner;
public class q2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0;
        int n=sc.nextInt();
        while(n>=0){
            int dig=n%10;
            sum+=dig;
            n/=10;
        }
        System.out.print(sum);
    }
}