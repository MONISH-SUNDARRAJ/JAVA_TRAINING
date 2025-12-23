import java.util.Scanner;
public class q37{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=sc.nextInt();
        System.out.print("Enter a number: ");
        int m=sc.nextInt();
        int count=0;
        while(n>0){
            int digit=n%10;
        if(digit==m){
            count++;
        }
        n/=10;
        }
        System.out.print(count);

    }
    
}