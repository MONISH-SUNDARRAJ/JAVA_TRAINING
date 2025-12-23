import java.util.Scanner;
public class q6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int tamp=n;
        int rev=0;
        while(n!=0){
        int dig=n%10;
        rev=rev*10+dig;
        n/=10;
        }
        if(tamp==rev){
            System.out.print("Palindrome");
        }
        else{
            System.out.print("Not a Palindrome");
        }
    }
}