import java.util.Scanner;
public class q7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0,ans=0,digit=0;
        int n=sc.nextInt();
        int temp=n;
        while(temp>0){
            sum++;
            temp/=10;
        }
        temp=n;     
        for(int i=0;i<=sum;i++){
        digit=temp%10;
        ans+=Math.pow(digit,sum);
        temp/=10;
    }
        if(ans==n){
            System.out.print("Armstrong");
        }
        else{
            System.out.print("Not an Armstrong");
        }
}
}
