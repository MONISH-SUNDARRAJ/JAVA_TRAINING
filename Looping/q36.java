import java.util.Scanner;
public class q36{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=sc.nextInt();
        int temp=n;
        System.out.print("Enter a digit to check: ");
        int m=sc.nextInt();
        int digit=0;
        while(n>0){
            digit=n%10;
        if(digit==m){
            System.out.println("Yes");
            break;
        }
        n/=10;
    }
    if(digit!=m){
        System.out.println("No");
        }
    }
}