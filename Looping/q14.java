
import java.util.Scanner;

public class q14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0,temp=0,fact,num=0,digit=0;
        int n=sc.nextInt();
        temp=n;
        while(temp>0){
            sum++;
            temp/=10;
        }
        temp=n;
        for (int i=0;i<sum;i++){
            digit=temp%10;
            fact=1;
            for(int j=1;j<=digit;j++){
            fact*=j;
            }
            num+=fact;
            temp/=10;
            // System.out.println("fact"+fact);
            // System.out.println("num"+fact);
            // System.out.println("digit"+fact);
              
        }
         if(num==n){
                System.out.println("strong number");
                // return;
        }else
        System.out.print("not strong number"+num);}
    }
