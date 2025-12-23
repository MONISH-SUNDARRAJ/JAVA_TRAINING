import java.util.Scanner;
public class q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=1;
        int n=sc.nextInt();
        while(n!=0){
            int dig=n%10;
            sum*=dig;
            n/=10;
        }
        System.out.print(sum);
    }
}