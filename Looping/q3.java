import java.util.Scanner;
public class q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0;
        int n=sc.nextInt();
        while(n!=0){
            sum++;
            n/=10;
            
        }
        System.out.print(sum);
    }
}