import java.util.Scanner;
public class q35{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n,len=0;
        while(temp>0){
            len++;
            temp/=10;
        }
        int digit=1,sum=0;
        for(int i=0;i<len-1;i++){
            digit*=10;
        }
        sum=n/digit;
        // System.out.println(sum);
        if(sum%2==0){
            System.err.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
}