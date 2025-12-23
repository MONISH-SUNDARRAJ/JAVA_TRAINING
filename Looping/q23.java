import java.util.Scanner;
public class q23 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int count=1;
        int m=sc.nextInt();
        int n=sc.nextInt();
            for(int i=0;i<n;i++){
                count*=m;  
            }
        System.out.print(count);
    }
}