import java.util.Scanner;
public class q20 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0;
        int n=sc.nextInt();
        while(n>=9){
            sum=0;
        while(n>0){
            int dig=n%10;
            sum+=dig;
            n/=10;
        }
        n=sum;
    }
        if(sum==1){
            System.out.print("magic number");
        }else{
            System.out.print("not a magic number");
        }
    }
}
