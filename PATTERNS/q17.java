import java.util.Scanner;
public class q17{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            for(int i=n;i>=2;i--){
                    for(int j=1;j<=n;j++){
                        if(i<=j)
                        if(i==1||i==j||j==n)
                        System.out.print("* ");
                    else
                        System.out.print("  ");
                    else
                        System.out.print(" ");
                    }
                    System.out.println();
                }
                for(int i=2;i<=n;i++){
                    for(int j=1;j<=n;j++){
                        if(i<=j)
                        if(i==1||i==j||j==n)
                        System.out.print("* ");
                    else
                        System.out.print("  ");
                    else
                        System.out.print(" ");
                    }
                    System.out.println();
                }
        }
    }