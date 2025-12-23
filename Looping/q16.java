import java.util.Scanner;
public class q16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0,div=0;
        sum=n*n;
        while(sum!=0){
            System.out.println("Sum"+sum);
            int dig=sum%10;
            div+=dig;
            sum/=10;
            // System.out.println("Sum "+sum);
            // System.out.println(dig);
            // System.out.println("div "+div);
            }
            if(n==div){
                System.out.print("it is neon number");
            }else{
                System.out.print("not neon");
            }
        }
    }


            
